/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongIterator
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.client.renderer.texture.TextureAtlas
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.Util
 *  net.minecraft.world.level.BlockAndTintGetter
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LightLayer
 *  net.minecraft.world.level.biome.Biome
 *  net.minecraft.world.level.biome.Biome.Precipitation
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos.MutableBlockPos
 *  net.minecraft.world.level.block.EntityBlock
 *  net.minecraft.core.Position
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.level.block.RenderShape
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.chunk.LevelChunkSection
 *  com.mojang.blaze3d.shaders.Uniform
 *  com.mojang.blaze3d.vertex.BufferUploader
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.VertexBuffer
 *  com.mojang.blaze3d.vertex.VertexBuffer.Usage
 *  com.mojang.blaze3d.vertex.VertexFormat.Mode
 *  net.minecraft.resources.ResourceLocation
 *  com.mojang.blaze3d.platform.Lighting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.core.SectionPos
 *  net.minecraft.client.Camera
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.MultiBufferSource.BufferSource
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.client.renderer.ItemBlockRenderTypes
 *  net.minecraft.util.RandomSource
 *  net.minecraft.client.renderer.ShaderInstance
 *  com.mojang.blaze3d.pipeline.TextureTarget
 *  com.mojang.blaze3d.shaders.FogShape
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.client.renderer.LevelRenderer
 *  net.minecraft.client.renderer.LightTexture
 *  net.minecraft.client.renderer.block.BlockRenderDispatcher
 *  net.minecraft.client.renderer.block.ModelBlockRenderer
 *  net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher
 *  com.mojang.blaze3d.vertex.VertexSorting
 *  net.minecraft.client.renderer.blockentity.BlockEntityRenderer
 *  net.minecraft.client.renderer.entity.EntityRenderDispatcher
 *  com.mojang.blaze3d.vertex.ByteBufferBuilder
 *  com.mojang.blaze3d.vertex.MeshData
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.lwjgl.opengl.GL11
 */
package net.donila.friend.client.okno;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.List;
import net.donila.friend.client.okno.МирКопия;
import net.donila.friend.client.okno.ОкноБориScreen;
import net.donila.friend.client.okno.СуществаВОкне;
import net.donila.friend.okno.ОкноБориСостояние;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.Util;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.core.Position;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.platform.Lighting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.core.SectionPos;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.client.renderer.ShaderInstance;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.shaders.FogShape;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import com.mojang.blaze3d.vertex.VertexSorting;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.lwjgl.opengl.GL11;

@Environment(value=EnvType.CLIENT)
public final class КамераБори {
    static ShaderInstance шейдер;
    static final float ВПОЛОБОРОТА = 40.0f;
    static final float НАКЛОН = 15.0f;
    static final float НАКЛОН_МИН = -10.0f;
    static final float НАКЛОН_МАКС = 80.0f;
    static final float ДАЛЬ = 4.2f;
    static final float ОБЗОР = 50.0f;
    static final float ТУМАН_ОТ = 22.0f;
    static final float ТУМАН_ДО = 30.0f;
    static final float ВЫРЕЗ = 1.25f;
    static final float ВЫРЕЗ_НЕ_ДОХОДЯ = 0.45f;
    static final float ВЫРЕЗ_ВЫШЕ_НОГ = 1.05f;
    static final float[] ЗЕМЛЯ;
    static final float ПОДСВЕТКА = 0.25f;
    static final int СВЕТ_БОРИ = 11;
    static final int СВЕТ_ВЕЩЕЙ = 9;
    static final int СВЕТ_СУЩЕСТВ = 9;
    private static final ResourceLocation ДОЖДЬ;
    private static final ResourceLocation СНЕГ;
    static final int ОСАДКИ_ВОКРУГ = 10;
    private static final float[] СТРУЙКА_X;
    private static final float[] СТРУЙКА_Z;
    static final long СТРОИТЬ_НС = 5000000L;
    static final float МЫШЬ_ВБОК = 240.0f;
    static final float МЫШЬ_ВВЕРХ = 120.0f;
    private static final float ГРАД = (float)Math.PI / 180;
    private static final Long2ObjectOpenHashMap<Сетка> СЕТКИ;
    private static ByteBufferBuilder[] буферы;
    private static TextureTarget картинка;
    private static TextureTarget маска;
    private static float база;
    private static float тянутоВбок;
    private static float тянутоВверх;
    private static boolean тянут;
    private static long было;
    private static float небо;
    private static float водаТиков;
    private static float водаОт;
    private static float водаДо;
    static final float ВОДА_ОТ = -8.0f;
    static final float ВОДА_ДО = 96.0f;
    private static final КамераЧастиц КАМЕРА_ЧАСТИЦ;

    private КамераБори() {
    }

    static boolean можно() {
        return шейдер != null;
    }

    static void взять() {
        тянут = true;
    }

    static void тянуть(double поШирине, double поВысоте) {
        тянутоВбок += (float)(поШирине * 240.0);
        тянутоВверх = Mth.clamp((float)(тянутоВверх + (float)(поВысоте * 120.0)), (float)-25.0f, (float)65.0f);
    }

    static void отпустить() {
        тянут = false;
    }

    static void закрыть() {
        for (Сетка с : СЕТКИ.values()) {
            КамераБори.освободить(с);
        }
        СЕТКИ.clear();
        МирКопия.ОН.убранные.clear();
        if (буферы != null) {
            for (ByteBufferBuilder б : буферы) {
                б.close();
            }
            буферы = null;
        }
        if (картинка != null) {
            картинка.destroyBuffers();
            картинка = null;
        }
        if (маска != null) {
            маска.destroyBuffers();
            маска = null;
        }
        база = Float.NaN;
        небо = Float.NaN;
        водаТиков = 0.0f;
        водаДо = 0.0f;
        водаОт = 0.0f;
        тянутоВбок = 0.0f;
        тянутоВверх = 0.0f;
        тянут = false;
        было = 0L;
    }

    private static void освободить(Сетка с) {
        for (VertexBuffer vb : с.слои()) {
            if (vb == null) continue;
            vb.close();
        }
    }

    static void рисовать(GuiGraphics g, LivingEntity кого, int x1, int y1, int x2, int y2, float доля) {
        float[] фон;
        Minecraft игра = Minecraft.getInstance();
        int w = x2 - x1;
        int h = y2 - y1;
        if (w <= 0 || h <= 0 || шейдер == null) {
            return;
        }
        g.flush();
        long сейчас = Util.getMillis();
        float dt = было == 0L ? 0.0f : Math.min(0.1f, (float)(сейчас - было) / 1000.0f);
        было = сейчас;
        Vec3 он = кого.getPosition(доля);
        float цель = Mth.rotLerp((float)доля, (float)кого.yBodyRotO, (float)кого.yBodyRot) + 180.0f - 40.0f;
        float f = база = Float.isNaN(база) ? цель : база + Mth.wrapDegrees((float)(цель - база)) * (1.0f - (float)Math.exp(-dt / 0.5f));
        if (!тянут) {
            float тает = (float)Math.exp(-dt / 0.25f);
            тянутоВбок *= тает;
            тянутоВверх *= тает;
        }
        float поворот = база + тянутоВбок;
        float наклон = Mth.clamp((float)(15.0f + тянутоВверх), (float)-10.0f, (float)80.0f);
        Vec3 середина = он.add(0.0, (double)(кого.getBbHeight() * 0.55f), 0.0);
        Vec3 камера = середина.subtract(Vec3.directionFromRotation((float)наклон, (float)поворот).scale((double)4.2f));
        КамераБори.строить(камера);
        ОкноБориСостояние с = ОкноБориScreen.состояние;
        float солнце = с == null ? 0.0f : с.солнце();
        float дождь = с == null ? 0.0f : с.дождь();
        float гроза = с == null ? 0.0f : с.гроза();
        МирКопия мир = МирКопия.ОН;
        int надГоловой = мир.getBrightness(LightLayer.SKY, BlockPos.containing((double)он.x, (double)(он.y + (double)кого.getEyeHeight()), (double)он.z));
        небо = Float.isNaN(небо) ? (float)надГоловой : небо + ((float)надГоловой - небо) * (1.0f - (float)Math.exp(-dt / 0.6f));
        float[] вода = КамераБори.вода(мир, камера, dt);
        float[] fArray = фон = вода != null ? вода : КамераБори.фон(мир, он, солнце, дождь, гроза, небо / 15.0f);
        if (картинка == null) {
            картинка = new TextureTarget(w, h, true, Minecraft.ON_OSX);
            маска = new TextureTarget(w, h, false, Minecraft.ON_OSX);
        } else if (КамераБори.картинка.width != w || КамераБори.картинка.height != h) {
            картинка.resize(w, h, Minecraft.ON_OSX);
            маска.resize(w, h, Minecraft.ON_OSX);
        }
        картинка.setClearColor(фон[0], фон[1], фон[2], 1.0f);
        картинка.clear(Minecraft.ON_OSX);
        картинка.bindWrite(true);
        Matrix4f проекция = new Matrix4f().perspective(0.87266463f, (float)w / (float)h, 0.05f, 128.0f);
        Matrix4f вид = new Matrix4f().rotateX(наклон * ((float)Math.PI / 180)).rotateY((поворот + 180.0f) * ((float)Math.PI / 180));
        КамераБори.мир(игра, проекция, вид, камера, середина, он, фон, солнце, дождь, гроза, w, h);
        КамераБори.вещиИБоря(игра, кого, проекция, вид, камера, середина, он, доля, поворот, наклон, фон);
        КамераБори.прозрачное(игра, проекция, вид, камера);
        КамераБори.частицы(игра, проекция, вид, камера, поворот, наклон, доля, фон);
        игра.getMainRenderTarget().bindWrite(true);
        КамераБори.вставить(g, игра, x1, y1, x2, y2);
    }

    private static float[] фон(МирКопия мир, Vec3 он, float солнце, float дождь, float гроза, float открыто) {
        float k;
        float серый;
        Biome место = мир.место(Mth.floor((double)он.x), Mth.floor((double)он.y), Mth.floor((double)он.z));
        int цвет = место != null ? место.getSkyColor() : 7907327;
        float яр = 0.18f + 0.82f * Mth.clamp((float)(Mth.cos((float)(солнце * ((float)Math.PI * 2))) * 2.0f + 0.5f), (float)0.0f, (float)1.0f);
        float r = (float)(цвет >> 16 & 0xFF) / 255.0f * яр;
        float g = (float)(цвет >> 8 & 0xFF) / 255.0f * яр;
        float b = (float)(цвет & 0xFF) / 255.0f * яр;
        if (дождь > 0.0f) {
            серый = (r * 0.3f + g * 0.59f + b * 0.11f) * 0.6f;
            k = 1.0f - дождь * 0.75f;
            r = r * k + серый * (1.0f - k);
            g = g * k + серый * (1.0f - k);
            b = b * k + серый * (1.0f - k);
        }
        if (гроза > 0.0f) {
            серый = (r * 0.3f + g * 0.59f + b * 0.11f) * 0.2f;
            k = 1.0f - гроза * 0.75f;
            r = r * k + серый * (1.0f - k);
            g = g * k + серый * (1.0f - k);
            b = b * k + серый * (1.0f - k);
        }
        float пещера = 0.035f;
        return new float[]{Mth.lerp((float)открыто, (float)пещера, (float)r), Mth.lerp((float)открыто, (float)пещера, (float)g), Mth.lerp((float)открыто, (float)(пещера * 1.25f), (float)b)};
    }

    private static float[] вода(МирКопия мир, Vec3 камера, float dt) {
        BlockPos где = BlockPos.containing((Position)камера);
        FluidState в = мир.getFluidState(где);
        boolean вВоде = в.is(FluidTags.WATER) && камера.y < (double)((float)где.getY() + в.getHeight((BlockGetter)мир, где));
        float тиков = dt * 20.0f;
        float f = водаТиков = вВоде ? Math.min(600.0f, водаТиков + тиков) : Math.max(0.0f, водаТиков - 10.0f * тиков);
        if (!вВоде) {
            водаДо = 0.0f;
            водаОт = 0.0f;
            return null;
        }
        float зрение = водаТиков >= 600.0f ? 1.0f : Mth.clamp((float)(водаТиков / 100.0f), (float)0.0f, (float)1.0f) * 0.6f + (водаТиков < 100.0f ? 0.0f : Mth.clamp((float)((водаТиков - 100.0f) / 500.0f), (float)0.0f, (float)1.0f)) * 0.39999998f;
        водаОт = -8.0f;
        водаДо = 96.0f * Math.max(0.25f, зрение);
        Biome место = мир.место(где.getX(), где.getY(), где.getZ());
        int цвет = место != null ? место.getWaterFogColor() : 329011;
        float r = (float)(цвет >> 16 & 0xFF) / 255.0f;
        float g = (float)(цвет >> 8 & 0xFF) / 255.0f;
        float b = (float)(цвет & 0xFF) / 255.0f;
        if (r > 0.0f && g > 0.0f && b > 0.0f) {
            float w = Math.min(1.0f / r, Math.min(1.0f / g, 1.0f / b));
            r = r * (1.0f - зрение) + r * w * зрение;
            g = g * (1.0f - зрение) + g * w * зрение;
            b = b * (1.0f - зрение) + b * w * зрение;
        }
        return new float[]{r, g, b};
    }

    private static float водаДоля(double отКамеры) {
        return водаДо > водаОт ? (float)КамераБори.зажать((отКамеры - (double)водаОт) / (double)(водаДо - водаОт), 0.0, 1.0) : 0.0f;
    }

    private static void строить(Vec3 камера) {
        МирКопия мир = МирКопия.ОН;
        for (long где : мир.убранные.toLongArray()) {
            Сетка с = (Сетка)СЕТКИ.remove(где);
            if (с == null) continue;
            КамераБори.освободить(с);
        }
        мир.убранные.clear();
        long начало = System.nanoTime();
        while (!мир.грязные.isEmpty() && System.nanoTime() - начало < 5000000L) {
            Сетка новая;
            long где = КамераБори.ближний(мир.грязные, камера);
            мир.грязные.remove(где);
            Сетка старая = (Сетка)СЕТКИ.remove(где);
            if (старая != null) {
                КамераБори.освободить(старая);
            }
            if ((новая = КамераБори.построить(мир, где, камера)) == null) continue;
            СЕТКИ.put(где, новая);
        }
    }

    private static long ближний(LongOpenHashSet какие, Vec3 камера) {
        long лучший = 0L;
        double ближе = Double.MAX_VALUE;
        LongIterator it = какие.iterator();
        while (it.hasNext()) {
            double dz;
            double dy;
            long где = it.nextLong();
            double dx = (double)(SectionPos.sectionToBlockCoord((int)SectionPos.x((long)где)) + 8) - камера.x;
            double d = dx * dx + (dy = (double)(SectionPos.sectionToBlockCoord((int)SectionPos.y((long)где)) + 8) - камера.y) * dy + (dz = (double)(SectionPos.sectionToBlockCoord((int)SectionPos.z((long)где)) + 8) - камера.z) * dz;
            if (!(d < ближе)) continue;
            ближе = d;
            лучший = где;
        }
        return лучший;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static Сетка построить(МирКопия мир, long где, Vec3 камера) {
        LevelChunkSection секция = мир.секция(где);
        if (секция == null || секция.hasOnlyAir()) {
            return null;
        }
        Minecraft игра = Minecraft.getInstance();
        BlockRenderDispatcher блоки = игра.getBlockRenderer();
        List слои = RenderType.chunkBufferLayers();
        if (буферы == null) {
            буферы = new ByteBufferBuilder[слои.size()];
            for (int i = 0; i < слои.size(); ++i) {
                КамераБори.буферы[i] = new ByteBufferBuilder(((RenderType)слои.get(i)).bufferSize());
            }
        }
        BufferBuilder[] строят = new BufferBuilder[слои.size()];
        PoseStack поза = new PoseStack();
        RandomSource случай = RandomSource.create();
        int ox = SectionPos.sectionToBlockCoord((int)SectionPos.x((long)где));
        int oy = SectionPos.sectionToBlockCoord((int)SectionPos.y((long)где));
        int oz = SectionPos.sectionToBlockCoord((int)SectionPos.z((long)где));
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        ArrayList<BlockEntity> вещи = new ArrayList<BlockEntity>();
        ModelBlockRenderer.enableCaching();
        try {
            for (int y = 0; y < 16; ++y) {
                for (int z = 0; z < 16; ++z) {
                    for (int x = 0; x < 16; ++x) {
                        EntityBlock сущ;
                        BlockEntity вещь;
                        Block i3;
                        RenderShape форма;
                        BlockState блок = секция.getBlockState(x, y, z);
                        if (блок.isAir()) continue;
                        p.set(ox + x, oy + y, oz + z);
                        FluidState вода = блок.getFluidState();
                        if (!вода.isEmpty()) {
                            int i2 = КамераБори.слой(слои, ItemBlockRenderTypes.getRenderLayer((FluidState)вода));
                            блоки.renderLiquid((BlockPos)p, (BlockAndTintGetter)мир, (VertexConsumer)КамераБори.строитель(строят, i2), блок, вода);
                        }
                        if ((форма = блок.getRenderShape()) == RenderShape.MODEL) {
                            int layerIdx = КамераБори.слой(слои, ItemBlockRenderTypes.getChunkRenderType((BlockState)блок));
                            поза.pushPose();
                            поза.translate((float)x, (float)y, (float)z);
                            блоки.renderBatched(блок, (BlockPos)p, (BlockAndTintGetter)мир, поза, (VertexConsumer)КамераБори.строитель(строят, layerIdx), true, случай);
                            поза.popPose();
                            continue;
                        }
                        if (форма != RenderShape.ENTITYBLOCK_ANIMATED || !((i3 = блок.getBlock()) instanceof EntityBlock) || (вещь = (сущ = (EntityBlock)i3).newBlockEntity(p.immutable(), блок)) == null) continue;
                        вещь.setLevel((Level)игра.level);
                        вещи.add(вещь);
                    }
                }
            }
        }
        finally {
            ModelBlockRenderer.clearCache();
        }
        VertexBuffer[] готово = new VertexBuffer[слои.size()];
        for (int i = 0; i < слои.size(); ++i) {
            MeshData сетка;
            MeshData class_98012 = сетка = строят[i] == null ? null : строят[i].build();
            if (сетка == null) continue;
            if (слои.get(i) == RenderType.translucent()) {
                сетка.sortQuads(буферы[i], VertexSorting.byDistance((float)((float)(камера.x - (double)ox)), (float)((float)(камера.y - (double)oy)), (float)((float)(камера.z - (double)oz))));
            }
            VertexBuffer vb = new VertexBuffer(VertexBuffer.Usage.STATIC);
            vb.bind();
            vb.upload(сетка);
            готово[i] = vb;
        }
        VertexBuffer.unbind();
        for (ByteBufferBuilder б : буферы) {
            б.clear();
        }
        return new Сетка(готово, вещи);
    }

    private static BufferBuilder строитель(BufferBuilder[] строят, int i) {
        if (строят[i] == null) {
            строят[i] = new BufferBuilder(буферы[i], VertexFormat.Mode.QUADS, DefaultVertexFormat.BLOCK);
        }
        return строят[i];
    }

    private static int слой(List<RenderType> слои, RenderType какой) {
        int i = слои.indexOf(какой);
        return i < 0 ? 0 : i;
    }

    private static void мир(Minecraft игра, Matrix4f проекция, Matrix4f вид, Vec3 камера, Vec3 середина, Vec3 он, float[] фон, float солнце, float дождь, float гроза, int w, int h) {
        int i;
        ShaderInstance sh = шейдер;
        List слои = RenderType.chunkBufferLayers();
        float д = 1.0f - Mth.clamp((float)(1.0f - (Mth.cos((float)(солнце * ((float)Math.PI * 2))) * 2.0f + 0.2f)), (float)0.0f, (float)1.0f);
        д *= 1.0f - дождь * 5.0f / 16.0f;
        float темнота = (д *= 1.0f - гроза * 5.0f / 16.0f) * 0.8f + 0.2f;
        float оттенок = Mth.lerp((float)0.35f, (float)темнота, (float)1.0f);
        Vec3 к = середина.subtract(камера);
        sh.safeGetUniform("SkyFactor").set(темнота * 0.95f + 0.05f);
        sh.safeGetUniform("SkyTint").set(оттенок, оттенок, 1.0f);
        sh.safeGetUniform("Gamma").set(1.0f);
        sh.safeGetUniform("Lift").set(0.25f);
        sh.safeGetUniform("CutTo").set((float)к.x, (float)к.y, (float)к.z);
        sh.safeGetUniform("CutRadius").set(1.25f);
        sh.safeGetUniform("CutEnd").set(1.0f - 0.45f / (float)к.length());
        sh.safeGetUniform("CutFeet").set((float)(он.y - камера.y) + 1.05f);
        sh.safeGetUniform("CapTint").set(ЗЕМЛЯ[0], ЗЕМЛЯ[1], ЗЕМЛЯ[2], 1.0f);
        sh.safeGetUniform("MaskSize").set((float)w, (float)h);
        sh.safeGetUniform("FogCenter").set((float)(он.x - камера.x), (float)(середина.y - камера.y), (float)(он.z - камера.z));
        sh.safeGetUniform("FogFrom").set(22.0f);
        sh.safeGetUniform("FogTo").set(30.0f);
        sh.safeGetUniform("FogTint").set(фон[0], фон[1], фон[2], 1.0f);
        sh.safeGetUniform("WaterFrom").set(водаОт);
        sh.safeGetUniform("WaterTo").set(водаДо);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)TextureAtlas.LOCATION_BLOCKS);
        int атлас = игра.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS).getId();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        маска.setClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        маска.clear(Minecraft.ON_OSX);
        маска.bindWrite(true);
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask((boolean)false);
        for (i = 0; i < слои.size(); ++i) {
            if (КамераБори.сквозь((RenderType)слои.get(i))) continue;
            КамераБори.нарисовать(игра, sh, слои, i, 1.0f, атлас, проекция, вид, камера);
        }
        картинка.bindWrite(true);
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc((int)515);
        RenderSystem.depthMask((boolean)true);
        GL11.glCullFace((int)1028);
        КамераБори.нарисовать(игра, sh, слои, слои.indexOf(RenderType.solid()), 2.0f, маска.getColorTextureId(), проекция, вид, камера);
        GL11.glCullFace((int)1029);
        RenderSystem.disableBlend();
        for (i = 0; i < слои.size(); ++i) {
            if (КамераБори.сквозь((RenderType)слои.get(i))) continue;
            КамераБори.нарисовать(игра, sh, слои, i, 0.0f, атлас, проекция, вид, камера);
        }
        VertexBuffer.unbind();
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void частицы(Minecraft игра, Matrix4f проекция, Matrix4f вид, Vec3 камера, float поворот, float наклон, float доля, float[] фон) {
        if (игра.level == null) {
            return;
        }
        картинка.bindWrite(true);
        Matrix4f былаПроекция = new Matrix4f((Matrix4fc)RenderSystem.getProjectionMatrix());
        VertexSorting былаСортировка = RenderSystem.getVertexSorting();
        float туманОт = RenderSystem.getShaderFogStart();
        float туманДо = RenderSystem.getShaderFogEnd();
        float[] туманЦвет = (float[])RenderSystem.getShaderFogColor().clone();
        FogShape туманФорма = RenderSystem.getShaderFogShape();
        Matrix4fStack стек = RenderSystem.getModelViewStack();
        RenderSystem.setProjectionMatrix((Matrix4f)проекция, (VertexSorting)VertexSorting.DISTANCE_TO_ORIGIN);
        стек.pushMatrix();
        стек.identity();
        стек.mul((Matrix4fc)вид);
        RenderSystem.applyModelViewMatrix();
        RenderSystem.setShaderFogStart((float)(водаДо > водаОт ? водаОт : 26.2f));
        RenderSystem.setShaderFogEnd((float)(водаДо > водаОт ? Math.min(водаДо, 34.2f) : 34.2f));
        RenderSystem.setShaderFogColor((float)фон[0], (float)фон[1], (float)фон[2], (float)1.0f);
        RenderSystem.setShaderFogShape((FogShape)FogShape.SPHERE);
        RenderSystem.enableDepthTest();
        КАМЕРА_ЧАСТИЦ.поставить(камера, поворот, наклон);
        try {
            игра.particleEngine.render(игра.gameRenderer.lightTexture(), (Camera)КАМЕРА_ЧАСТИЦ, доля);
        }
        finally {
            стек.popMatrix();
            RenderSystem.applyModelViewMatrix();
            RenderSystem.setProjectionMatrix((Matrix4f)былаПроекция, (VertexSorting)былаСортировка);
            RenderSystem.setShaderFogStart((float)туманОт);
            RenderSystem.setShaderFogEnd((float)туманДо);
            RenderSystem.setShaderFogColor((float)туманЦвет[0], (float)туманЦвет[1], (float)туманЦвет[2], (float)туманЦвет[3]);
            RenderSystem.setShaderFogShape((FogShape)туманФорма);
            RenderSystem.disableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask((boolean)true);
        }
    }

    private static void прозрачное(Minecraft игра, Matrix4f проекция, Matrix4f вид, Vec3 камера) {
        ShaderInstance sh = шейдер;
        List слои = RenderType.chunkBufferLayers();
        картинка.bindWrite(true);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)TextureAtlas.LOCATION_BLOCKS);
        int атлас = игра.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS).getId();
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc((int)515);
        RenderSystem.depthMask((boolean)true);
        RenderSystem.enableCull();
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate((int)770, (int)771, (int)1, (int)771);
        sh.safeGetUniform("CutRadius").set(0.0f);
        for (int i = 0; i < слои.size(); ++i) {
            if (!КамераБори.сквозь((RenderType)слои.get(i))) continue;
            КамераБори.нарисовать(игра, sh, слои, i, 0.0f, атлас, проекция, вид, камера);
        }
        sh.safeGetUniform("CutRadius").set(1.25f);
        VertexBuffer.unbind();
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    }

    private static boolean сквозь(RenderType слой) {
        return слой == RenderType.translucent() || слой == RenderType.tripwire();
    }

    private static void нарисовать(Minecraft игра, ShaderInstance sh, List<RenderType> слои, int i, float режим, int вМаске, Matrix4f проекция, Matrix4f вид, Vec3 камера) {
        if (i < 0) {
            return;
        }
        RenderType слой = слои.get(i);
        игра.getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS).setFilter(false, слой != RenderType.cutout());
        sh.setDefaultUniforms(VertexFormat.Mode.QUADS, вид, проекция, игра.getWindow());
        sh.safeGetUniform("ColorModulator").set(1.0f, 1.0f, 1.0f, 1.0f);
        sh.safeGetUniform("AlphaCut").set(слой == RenderType.cutoutMipped() ? 0.5f : (слой == RenderType.cutout() || слой == RenderType.tripwire() ? 0.1f : 0.0f));
        sh.safeGetUniform("Mode").set(режим);
        sh.setSampler("MaskSampler", вМаске);
        sh.apply();
        Uniform сдвиг = sh.CHUNK_OFFSET;
        for (Long2ObjectMap.Entry е : СЕТКИ.long2ObjectEntrySet()) {
            VertexBuffer vb = ((Сетка)е.getValue()).слои()[i];
            if (vb == null) continue;
            long где = е.getLongKey();
            if (сдвиг != null) {
                сдвиг.set((float)((double)SectionPos.sectionToBlockCoord((int)SectionPos.x((long)где)) - камера.x), (float)((double)SectionPos.sectionToBlockCoord((int)SectionPos.y((long)где)) - камера.y), (float)((double)SectionPos.sectionToBlockCoord((int)SectionPos.z((long)где)) - камера.z));
                сдвиг.upload();
            }
            vb.bind();
            vb.draw();
        }
        if (сдвиг != null) {
            сдвиг.set(0.0f, 0.0f, 0.0f);
        }
        sh.clear();
    }

    private static float дымка(Vec3 т, Vec3 камера, Vec3 он, Vec3 середина) {
        double dx = т.x - (он.x - камера.x);
        double dy = т.y - (середина.y - камера.y);
        double dz = т.z - (он.z - камера.z);
        double d = Math.max(Math.sqrt(dx * dx + dz * dz), Math.abs(dy));
        double q = КамераБори.зажать((d - 22.0) / 8.0, 0.0, 1.0);
        return Math.max((float)(q * q * (3.0 - 2.0 * q)), КамераБори.водаДоля(т.length()));
    }

    private static double зажать(double x, double a, double b) {
        return Math.max(a, Math.min(b, x));
    }

    private static void вДымке(MultiBufferSource.BufferSource буфер, float доля, float[] фон, Runnable что) {
        if (доля <= 0.001f) {
            что.run();
            буфер.endBatch();
            return;
        }
        float былоОт = RenderSystem.getShaderFogStart();
        float былоДо = RenderSystem.getShaderFogEnd();
        float[] былЦвет = (float[])RenderSystem.getShaderFogColor().clone();
        RenderSystem.setShaderFogStart((float)-1.0f);
        RenderSystem.setShaderFogEnd((float)0.0f);
        RenderSystem.setShaderFogColor((float)фон[0], (float)фон[1], (float)фон[2], (float)доля);
        что.run();
        буфер.endBatch();
        RenderSystem.setShaderFogStart((float)былоОт);
        RenderSystem.setShaderFogEnd((float)былоДо);
        RenderSystem.setShaderFogColor((float)былЦвет[0], (float)былЦвет[1], (float)былЦвет[2], (float)былЦвет[3]);
    }

    private static void вещиИБоря(Minecraft игра, LivingEntity кого, Matrix4f проекция, Matrix4f вид, Vec3 камера, Vec3 середина, Vec3 он, float доля, float поворот, float наклон, float[] фон) {
        Matrix4f былаПроекция = new Matrix4f((Matrix4fc)RenderSystem.getProjectionMatrix());
        VertexSorting былаСортировка = RenderSystem.getVertexSorting();
        RenderSystem.setProjectionMatrix((Matrix4f)проекция, (VertexSorting)VertexSorting.DISTANCE_TO_ORIGIN);
        Matrix4fStack стопка = RenderSystem.getModelViewStack();
        стопка.pushMatrix();
        стопка.set((Matrix4fc)вид);
        RenderSystem.applyModelViewMatrix();
        Lighting.setupLevel();
        MultiBufferSource.BufferSource буфер = игра.renderBuffers().bufferSource();
        PoseStack поза = new PoseStack();
        МирКопия мир = МирКопия.ОН;
        Vec3 к = середина.subtract(камера);
        float ноги = (float)(он.y - камера.y);
        BlockEntityRenderDispatcher рисуетВещи = игра.getBlockEntityRenderDispatcher();
        for (Object с : СЕТКИ.values()) {
            for (BlockEntity вещь : ((Сетка)с).вещи()) {
                BlockEntityRenderer р = рисуетВещи.getRenderer(вещь);
                BlockPos p = вещь.getBlockPos();
                float туман = КамераБори.дымка(p.getCenter().subtract(камера), камера, он, середина);
                if (р == null || туман >= 0.999f || КамераБори.вырезано(p.getCenter().subtract(камера), к, ноги)) continue;
                поза.pushPose();
                поза.translate((double)p.getX() - камера.x, (double)p.getY() - камера.y, (double)p.getZ() - камера.z);
                КамераБори.вДымке(буфер, туман, фон, () -> {
                    try {
                        р.render(вещь, доля, поза, (MultiBufferSource)буфер, КамераБори.свет(мир, p, 9), OverlayTexture.NO_OVERLAY);
                    }
                    catch (RuntimeException runtimeException) {
                        // empty catch block
                    }
                });
                поза.popPose();
            }
        }
        EntityRenderDispatcher рисуетСуществ = игра.getEntityRenderDispatcher();
        рисуетСуществ.overrideCameraOrientation(new Quaternionf().rotationYXZ((float)Math.PI - поворот * ((float)Math.PI / 180), -наклон * ((float)Math.PI / 180), 0.0f));
        рисуетСуществ.setRenderShadow(false);
        for (Entity кто : СуществаВОкне.кого()) {
            Vec3 где = кто.getPosition(доля);
            Vec3 серединаКто = где.add(0.0, (double)кто.getBbHeight() * 0.5, 0.0).subtract(камера);
            float туман = КамераБори.дымка(серединаКто, камера, он, середина);
            BlockPos ногиКто = BlockPos.containing((double)где.x, (double)(где.y + 0.1), (double)где.z);
            if (туман >= 0.999f || КамераБори.вырезано(серединаКто, к, ноги) || мир.есть(ногиКто) && мир.getBlockState(ногиКто).isSolidRender((BlockGetter)мир, ногиКто)) continue;
            int светКто = КамераБори.свет(мир, BlockPos.containing((double)где.x, (double)(где.y + (double)кто.getEyeHeight()), (double)где.z), 9);
            КамераБори.вДымке(буфер, туман, фон, () -> {
                try {
                    RenderSystem.runAsFancy(() -> рисуетСуществ.render(кто, где.x - камера.x, где.y - камера.y, где.z - камера.z, Mth.lerp((float)доля, (float)кто.yRotO, (float)кто.getYRot()), доля, поза, (MultiBufferSource)буфер, светКто));
                }
                catch (RuntimeException runtimeException) {
                    // empty catch block
                }
            });
        }
        int свет = КамераБори.свет(мир, BlockPos.containing((double)он.x, (double)(он.y + (double)кого.getEyeHeight()), (double)он.z), 11);
        RenderSystem.runAsFancy(() -> рисуетСуществ.render((Entity)кого, он.x - камера.x, он.y - камера.y, он.z - камера.z, Mth.lerp((float)доля, (float)кого.yRotO, (float)кого.getYRot()), доля, поза, (MultiBufferSource)буфер, свет));
        буфер.endBatch();
        рисуетСуществ.setRenderShadow(true);
        КамераБори.осадки(игра, мир, камера, доля);
        Lighting.setupFor3DItems();
        стопка.popMatrix();
        RenderSystem.applyModelViewMatrix();
        RenderSystem.setProjectionMatrix((Matrix4f)былаПроекция, (VertexSorting)былаСортировка);
    }

    private static void осадки(Minecraft игра, МирКопия мир, Vec3 камера, float доля) {
        float сила;
        ОкноБориСостояние с = ОкноБориScreen.состояние;
        float f = сила = с == null ? 0.0f : с.дождь();
        if (сила <= 0.0f) {
            return;
        }
        игра.gameRenderer.lightTexture().turnOnLightLayer();
        int i = Mth.floor((double)камера.x);
        int j = Mth.floor((double)камера.y);
        int k = Mth.floor((double)камера.z);
        int l = 10;
        int m = -1;
        long тики = Util.getMillis() / 50L;
        float g = (float)тики + доля;
        Tesselator т = Tesselator.getInstance();
        BufferBuilder б = null;
        RenderSystem.disableCull();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask((boolean)false);
        RenderSystem.setShader(GameRenderer::getParticleShader);
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int n = k - l; n <= k + l; ++n) {
            for (int o = i - l; o <= i + l; ++o) {
                Biome место = мир.место(o, j, n);
                int q = мир.верх(o, n);
                if (место == null || !место.hasPrecipitation() || q == Integer.MIN_VALUE) continue;
                int по = (n - k + 16) * 32 + o - i + 16;
                double d = (double)СТРУЙКА_X[по] * 0.5;
                double e = (double)СТРУЙКА_Z[по] * 0.5;
                int r = Math.max(j - l, q);
                int s = Math.max(j + l, q);
                int t = Math.max(q, j);
                if (r == s) continue;
                RandomSource случай = RandomSource.create((long)(o * o * 3121 + o * 45238971 ^ n * n * 418711 + n * 13761));
                p.set(o, r, n);
                Biome.Precipitation что = место.getPrecipitationAt((BlockPos)p);
                float x1 = (float)((double)o - камера.x - d + 0.5);
                float z1 = (float)((double)n - камера.z - e + 0.5);
                float x2 = (float)((double)o - камера.x + d + 0.5);
                float z2 = (float)((double)n - камера.z + e + 0.5);
                float верх = (float)((double)s - камера.y);
                float низ = (float)((double)r - камера.y);
                double dx = (double)o + 0.5 - камера.x;
                double dz = (double)n + 0.5 - камера.z;
                float даль = (float)Math.sqrt(dx * dx + dz * dz) / (float)l;
                p.set(o, t, n);
                int свет = LevelRenderer.getLightColor((BlockAndTintGetter)мир, (BlockPos)p);
                if (что == Biome.Precipitation.RAIN) {
                    if (m != 0) {
                        if (m >= 0) {
                            BufferUploader.drawWithShader((MeshData)б.buildOrThrow());
                        }
                        m = 0;
                        RenderSystem.setShaderTexture((int)0, (ResourceLocation)ДОЖДЬ);
                        б = т.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
                    }
                    int u = (int)(тики & 0x1FFFFL);
                    int v = o * o * 3121 + o * 45238971 + n * n * 418711 + n * 13761 & 0xFF;
                    float h = 3.0f + случай.nextFloat();
                    float сдвиг = -((float)(u + v) + доля) / 32.0f * h % 32.0f;
                    float а = ((1.0f - даль * даль) * 0.5f + 0.5f) * сила;
                    б.addVertex(x1, верх, z1).setUv(0.0f, (float)r * 0.25f + сдвиг).setColor(1.0f, 1.0f, 1.0f, а).setLight(свет);
                    б.addVertex(x2, верх, z2).setUv(1.0f, (float)r * 0.25f + сдвиг).setColor(1.0f, 1.0f, 1.0f, а).setLight(свет);
                    б.addVertex(x2, низ, z2).setUv(1.0f, (float)s * 0.25f + сдвиг).setColor(1.0f, 1.0f, 1.0f, а).setLight(свет);
                    б.addVertex(x1, низ, z1).setUv(0.0f, (float)s * 0.25f + сдвиг).setColor(1.0f, 1.0f, 1.0f, а).setLight(свет);
                    continue;
                }
                if (что != Biome.Precipitation.SNOW) continue;
                if (m != 1) {
                    if (m >= 0) {
                        BufferUploader.drawWithShader((MeshData)б.buildOrThrow());
                    }
                    m = 1;
                    RenderSystem.setShaderTexture((int)0, (ResourceLocation)СНЕГ);
                    б = т.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
                }
                float падает = -((float)(тики & 0x1FFL) + доля) / 512.0f;
                float вбок = (float)(случай.nextDouble() + (double)g * 0.01 * (double)((float)случай.nextGaussian()));
                float вниз = (float)(случай.nextDouble() + (double)(g * (float)случай.nextGaussian()) * 0.001);
                float а = ((1.0f - даль * даль) * 0.3f + 0.5f) * сила;
                int небо = ((свет >> 16 & 0xFFFF) * 3 + 240) / 4;
                int факел = ((свет & 0xFFFF) * 3 + 240) / 4;
                б.addVertex(x1, верх, z1).setUv(0.0f + вбок, (float)r * 0.25f + падает + вниз).setColor(1.0f, 1.0f, 1.0f, а).setUv2(факел, небо);
                б.addVertex(x2, верх, z2).setUv(1.0f + вбок, (float)r * 0.25f + падает + вниз).setColor(1.0f, 1.0f, 1.0f, а).setUv2(факел, небо);
                б.addVertex(x2, низ, z2).setUv(1.0f + вбок, (float)s * 0.25f + падает + вниз).setColor(1.0f, 1.0f, 1.0f, а).setUv2(факел, небо);
                б.addVertex(x1, низ, z1).setUv(0.0f + вбок, (float)s * 0.25f + падает + вниз).setColor(1.0f, 1.0f, 1.0f, а).setUv2(факел, небо);
            }
        }
        if (m >= 0) {
            BufferUploader.drawWithShader((MeshData)б.buildOrThrow());
        }
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.depthMask((boolean)true);
        игра.gameRenderer.lightTexture().turnOffLightLayer();
    }

    private static int свет(МирКопия мир, BlockPos p, int неТемнее) {
        return LightTexture.pack((int)Math.max(мир.getBrightness(LightLayer.BLOCK, p), неТемнее), (int)мир.getBrightness(LightLayer.SKY, p));
    }

    private static boolean вырезано(Vec3 т, Vec3 к, float ноги) {
        double l2 = к.lengthSqr();
        if (l2 < 1.0E-4 || т.y <= (double)(ноги + 1.05f)) {
            return false;
        }
        double t = т.dot(к) / l2;
        return t > 0.0 && t < 1.0 - (double)0.45f / Math.sqrt(l2) && т.distanceTo(к.scale(t)) < 1.25;
    }

    private static void вставить(GuiGraphics g, Minecraft игра, int x1, int y1, int x2, int y2) {
        float gs = (float)игра.getWindow().getGuiScale();
        float ax = (float)x1 / gs;
        float ay = (float)y1 / gs;
        float bx = (float)x2 / gs;
        float by = (float)y2 / gs;
        Matrix4f m = g.pose().last().pose();
        RenderSystem.disableDepthTest();
        RenderSystem.disableBlend();
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture((int)0, (int)картинка.getColorTextureId());
        BufferBuilder б = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        б.addVertex(m, ax, ay, 0.0f).setUv(0.0f, 1.0f);
        б.addVertex(m, ax, by, 0.0f).setUv(0.0f, 0.0f);
        б.addVertex(m, bx, by, 0.0f).setUv(1.0f, 0.0f);
        б.addVertex(m, bx, ay, 0.0f).setUv(1.0f, 1.0f);
        BufferUploader.drawWithShader((MeshData)б.buildOrThrow());
        RenderSystem.enableDepthTest();
    }

    static {
        ЗЕМЛЯ = new float[]{0.07f, 0.06f, 0.055f};
        ДОЖДЬ = ResourceLocation.withDefaultNamespace((String)"textures/environment/rain.png");
        СНЕГ = ResourceLocation.withDefaultNamespace((String)"textures/environment/snow.png");
        СТРУЙКА_X = new float[1024];
        СТРУЙКА_Z = new float[1024];
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 32; ++j) {
                float f = j - 16;
                float g = i - 16;
                float h = Mth.sqrt((float)(f * f + g * g));
                КамераБори.СТРУЙКА_X[i << 5 | j] = -g / h;
                КамераБори.СТРУЙКА_Z[i << 5 | j] = f / h;
            }
        }
        СЕТКИ = new Long2ObjectOpenHashMap();
        база = Float.NaN;
        небо = Float.NaN;
        КАМЕРА_ЧАСТИЦ = new КамераЧастиц();
    }

    @Environment(value=EnvType.CLIENT)
    private record Сетка(VertexBuffer[] слои, List<BlockEntity> вещи) {
    }

    @Environment(value=EnvType.CLIENT)
    private static final class КамераЧастиц
    extends Camera {
        private КамераЧастиц() {
        }

        void поставить(Vec3 где, float поворот, float наклон) {
            this.setPosition(где);
            this.setRotation(поворот, наклон);
        }
    }
}

