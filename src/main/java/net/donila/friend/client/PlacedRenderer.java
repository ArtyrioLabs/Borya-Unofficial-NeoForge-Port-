/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager$DestFactor
 *  com.mojang.blaze3d.platform.GlStateManager$SourceFactor
 *  com.mojang.blaze3d.systems.RenderSystem
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.network.chat.Component
 *  com.mojang.blaze3d.vertex.BufferUploader
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat.Mode
 *  net.minecraft.client.Minecraft
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.PoseStack.Pose
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  com.mojang.blaze3d.vertex.MeshData
 */
package net.donila.friend.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.List;
import java.util.Locale;
import net.donila.friend.home.HomeGuess;
import net.donila.friend.home.HomeZones;
import net.donila.friend.home.PlacedAsk;
import net.donila.friend.home.PlacedMarks;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import com.mojang.blaze3d.vertex.MeshData;

@Environment(value=EnvType.CLIENT)
public final class PlacedRenderer {
    private static final int ОКРЕСТ = 48;
    private static final int КАЖДЫЕ = 20;
    private static final float[] ЦВЕТ = new float[]{1.0f, 0.78f, 0.25f};
    private static int режим;
    private static int ждать;
    private static LongOpenHashSet клетки;
    private static int[] рёбра;
    private static List<HomeZones.Зона> зоны;

    private PlacedRenderer() {
    }

    public static int toggle() {
        режим = (режим + 1) % 3;
        ждать = 0;
        if (режим == 0) {
            PlacedRenderer.forget();
        }
        return режим;
    }

    public static void forget() {
        клетки = new LongOpenHashSet();
        рёбра = new int[0];
        зоны = List.of();
    }

    public static void tick(Minecraft client) {
        if (режим == 0 || client.player == null || client.getConnection() == null) {
            return;
        }
        if (--ждать > 0) {
            return;
        }
        ждать = 20;
        ClientPlayNetworking.send((CustomPacketPayload)new PlacedAsk(48));
    }

    public static void accept(PlacedMarks marks) {
        if (режим == 0) {
            return;
        }
        LongOpenHashSet новые = new LongOpenHashSet(marks.cells());
        if (!новые.equals((Object)клетки)) {
            клетки = новые;
            рёбра = PlacedRenderer.контур(новые);
        }
    }

    public static void accept(HomeZones оценки) {
        if (режим == 0) {
            return;
        }
        зоны = оценки.зоны();
        Minecraft client = Minecraft.getInstance();
        if (режим != 2 || client.player == null) {
            return;
        }
        HomeZones.Зона здесь = PlacedRenderer.где(client.player.getX(), client.player.getZ());
        client.player.displayClientMessage((Component)Component.literal((String)(здесь == null ? "[дом] зон рядом нет" : String.format(Locale.ROOT, "[дом] %.0f%%, %s — %s%s", (double)здесь.вероятность() * 100.0, HomeGuess.ступень((double)((double)здесь.вероятность())).слово, HomeGuess.словами(здесь.улики()), HomeGuess.материалом(здесь.доли()).isEmpty() ? "" : "; " + HomeGuess.материалом(здесь.доли())) + (здесь.природные() < 0.05f ? "" : String.format(Locale.ROOT, "; стены природные %.0f%%", Float.valueOf(здесь.природные() * 100.0f))) + (здесь.обжито() < 0.05f ? "" : String.format(Locale.ROOT, "; обжито %.0f%%", Float.valueOf(здесь.обжито() * 100.0f))) + (String)(здесь.боря() < 0 ? "" : "; Боря: «" + HomeGuess.Ступень.values()[здесь.боря()].слово + "»"))), true);
    }

    private static HomeZones.Зона где(double px, double pz) {
        HomeZones.Зона ближе = null;
        double лучше = Double.MAX_VALUE;
        for (HomeZones.Зона з : зоны) {
            if (PlacedRenderer.внутри(з, px, pz)) {
                return з;
            }
            double cx = 0.0;
            double cz = 0.0;
            for (int i = 0; i < з.x().length; ++i) {
                cx += (double)(з.x()[i] / (float)з.x().length);
                cz += (double)(з.z()[i] / (float)з.z().length);
            }
            double д = (cx - px) * (cx - px) + (cz - pz) * (cz - pz);
            if (!(д < лучше)) continue;
            лучше = д;
            ближе = з;
        }
        return ближе;
    }

    private static boolean внутри(HomeZones.Зона з, double px, double pz) {
        int n = з.x().length;
        for (int i = 0; i < n; ++i) {
            int j = (i + 1) % n;
            if (!((double)(з.x()[j] - з.x()[i]) * (pz - (double)з.z()[i]) - (double)(з.z()[j] - з.z()[i]) * (px - (double)з.x()[i]) < 0.0)) continue;
            return false;
        }
        return true;
    }

    public static int[] контур(LongOpenHashSet s) {
        IntArrayList out = new IntArrayList();
        LongOpenHashSet[] видел = new LongOpenHashSet[]{new LongOpenHashSet(), new LongOpenHashSet(), new LongOpenHashSet()};
        LongIterator longIterator = s.iterator();
        while (longIterator.hasNext()) {
            long к = (Long)longIterator.next();
            int x = BlockPos.getX((long)к);
            int y = BlockPos.getY((long)к);
            int z = BlockPos.getZ((long)к);
            for (int ось = 0; ось < 3; ++ось) {
                for (int a = 0; a <= 1; ++a) {
                    for (int b = 0; b <= 1; ++b) {
                        boolean p11;
                        boolean p01;
                        boolean p10;
                        boolean p00;
                        int ez;
                        int ey;
                        int ex = x + (ось == 0 ? 0 : a);
                        if (!видел[ось].add(BlockPos.asLong((int)ex, (int)(ey = y + (ось == 1 ? 0 : (ось == 0 ? a : b))), (int)(ez = z + (ось == 2 ? 0 : b))))) continue;
                        if (ось == 0) {
                            p00 = s.contains(BlockPos.asLong((int)ex, (int)(ey - 1), (int)(ez - 1)));
                            p10 = s.contains(BlockPos.asLong((int)ex, (int)ey, (int)(ez - 1)));
                            p01 = s.contains(BlockPos.asLong((int)ex, (int)(ey - 1), (int)ez));
                            p11 = s.contains(BlockPos.asLong((int)ex, (int)ey, (int)ez));
                        } else if (ось == 1) {
                            p00 = s.contains(BlockPos.asLong((int)(ex - 1), (int)ey, (int)(ez - 1)));
                            p10 = s.contains(BlockPos.asLong((int)ex, (int)ey, (int)(ez - 1)));
                            p01 = s.contains(BlockPos.asLong((int)(ex - 1), (int)ey, (int)ez));
                            p11 = s.contains(BlockPos.asLong((int)ex, (int)ey, (int)ez));
                        } else {
                            p00 = s.contains(BlockPos.asLong((int)(ex - 1), (int)(ey - 1), (int)ez));
                            p10 = s.contains(BlockPos.asLong((int)ex, (int)(ey - 1), (int)ez));
                            p01 = s.contains(BlockPos.asLong((int)(ex - 1), (int)ey, (int)ez));
                            p11 = s.contains(BlockPos.asLong((int)ex, (int)ey, (int)ez));
                        }
                        int n = (p00 ? 1 : 0) + (p10 ? 1 : 0) + (p01 ? 1 : 0) + (p11 ? 1 : 0);
                        if (n != 1 && n != 3 && (n != 2 || p00 != p11)) continue;
                        out.add(ex);
                        out.add(ey);
                        out.add(ez);
                        out.add(ex + (ось == 0 ? 1 : 0));
                        out.add(ey + (ось == 1 ? 1 : 0));
                        out.add(ez + (ось == 2 ? 1 : 0));
                    }
                }
            }
        }
        return out.toIntArray();
    }

    public static void render(WorldRenderContext context) {
        if (режим == 0 || (режим == 1 ? рёбра.length == 0 : зоны.isEmpty())) {
            return;
        }
        PoseStack stack = context.matrixStack();
        Vec3 камера = context.camera().getPosition();
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
        RenderSystem.lineWidth((float)2.5f);
        RenderSystem.depthMask((boolean)false);
        RenderSystem.disableCull();
        RenderSystem.setShader(GameRenderer::getRendertypeLinesShader);
        RenderSystem.disableDepthTest();
        PlacedRenderer.показать(stack, камера, 0.3f);
        RenderSystem.enableDepthTest();
        PlacedRenderer.показать(stack, камера, 1.0f);
        RenderSystem.enableCull();
        RenderSystem.depthMask((boolean)true);
        RenderSystem.disableBlend();
    }

    private static void показать(PoseStack stack, Vec3 камера, float альфа) {
        BufferBuilder buffer = Tesselator.getInstance().begin(VertexFormat.Mode.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL);
        PoseStack.Pose pose = stack.last();
        if (режим == 1) {
            int i = 0;
            while (i + 5 < рёбра.length) {
                PlacedRenderer.линия(buffer, pose, камера, ЦВЕТ, альфа, рёбра[i], рёбра[i + 1], рёбра[i + 2], рёбра[i + 3], рёбра[i + 4], рёбра[i + 5]);
                i += 6;
            }
        } else {
            for (HomeZones.Зона з : зоны) {
                float[] цвет = PlacedRenderer.цвет(з.вероятность());
                int n = з.x().length;
                for (int i = 0; i < n; ++i) {
                    int j = (i + 1) % n;
                    PlacedRenderer.линия(buffer, pose, камера, цвет, альфа, з.x()[i], з.низ(), з.z()[i], з.x()[j], з.низ(), з.z()[j]);
                    PlacedRenderer.линия(buffer, pose, камера, цвет, альфа, з.x()[i], з.верх(), з.z()[i], з.x()[j], з.верх(), з.z()[j]);
                    PlacedRenderer.линия(buffer, pose, камера, цвет, альфа, з.x()[i], з.низ(), з.z()[i], з.x()[i], з.верх(), з.z()[i]);
                }
            }
        }
        BufferUploader.drawWithShader((MeshData)buffer.buildOrThrow());
    }

    private static float[] цвет(float p) {
        float[] fArray;
        switch (HomeGuess.ступень(p)) {
            default: {
                throw new MatchException(null, null);
            }
            case ПОСТРОЙКА: {
                float[] fArray2 = new float[3];
                fArray2[0] = 0.6f;
                fArray2[1] = 0.6f;
                fArray = fArray2;
                fArray2[2] = 0.6f;
                break;
            }
            case ВРЕМЯНКА: {
                float[] fArray3 = new float[3];
                fArray3[0] = 1.0f;
                fArray3[1] = 0.65f;
                fArray = fArray3;
                fArray3[2] = 0.2f;
                break;
            }
            case ПОЧТИ_ДОМ: {
                float[] fArray4 = new float[3];
                fArray4[0] = 0.75f;
                fArray4[1] = 0.95f;
                fArray = fArray4;
                fArray4[2] = 0.3f;
                break;
            }
            case ДОМ: {
                float[] fArray5 = new float[3];
                fArray5[0] = 0.25f;
                fArray5[1] = 1.0f;
                fArray = fArray5;
                fArray5[2] = 0.35f;
            }
        }
        return fArray;
    }

    private static void линия(BufferBuilder buffer, PoseStack.Pose pose, Vec3 камера, float[] цвет, float альфа, double x1, double y1, double z1, double x2, double y2, double z2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;
        double длина = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (длина < 1.0E-9) {
            return;
        }
        float nx = (float)(dx / длина);
        float ny = (float)(dy / длина);
        float nz = (float)(dz / длина);
        buffer.addVertex(pose, (float)(x1 - камера.x), (float)(y1 - камера.y), (float)(z1 - камера.z)).setColor(цвет[0], цвет[1], цвет[2], альфа).setNormal(pose, nx, ny, nz);
        buffer.addVertex(pose, (float)(x2 - камера.x), (float)(y2 - камера.y), (float)(z2 - камера.z)).setColor(цвет[0], цвет[1], цвет[2], альфа).setNormal(pose, nx, ny, nz);
    }

    static {
        клетки = new LongOpenHashSet();
        рёбра = new int[0];
        зоны = List.of();
    }
}

