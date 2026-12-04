/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.task;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.nodes.built.Built;
import net.donila.friend.task.Afar;
import net.donila.friend.task.Ashore;
import net.donila.friend.task.BedCarry;
import net.donila.friend.task.Boom;
import net.donila.friend.task.Faint;
import net.donila.friend.task.Fallen;
import net.donila.friend.task.Fear;
import net.donila.friend.task.Fight;
import net.donila.friend.task.Foe;
import net.donila.friend.task.Follow;
import net.donila.friend.task.Grumble;
import net.donila.friend.task.Hide;
import net.donila.friend.task.HomeIdle;
import net.donila.friend.task.NothingToDo;
import net.donila.friend.task.Pickup;
import net.donila.friend.task.Sleep;
import net.donila.friend.task.Task;
import net.donila.friend.task.Tell;
import net.donila.friend.task.Wood;
import net.donila.friend.task.Блоки;
import net.donila.friend.task.Вернуть;
import net.donila.friend.task.ГрустьОКирке;
import net.donila.friend.task.ДелаетВещи;
import net.donila.friend.task.ДержитРыбу;
import net.donila.friend.task.ДержитЦенное;
import net.donila.friend.task.Добывает;
import net.donila.friend.task.ДомойПешком;
import net.donila.friend.task.ЗаПодарком;
import net.donila.friend.task.ЗаСаженцами;
import net.donila.friend.task.Замурован;
import net.donila.friend.task.ИграетСКристаллами;
import net.donila.friend.task.Инструмент;
import net.donila.friend.task.КопаетКамень;
import net.donila.friend.task.НоваяКирка;
import net.donila.friend.task.ОтдаётРуду;
import net.donila.friend.task.ПодбираетРуду;
import net.donila.friend.task.Поесть;
import net.donila.friend.task.ПоказываетРуду;
import net.donila.friend.task.Получил;
import net.donila.friend.task.ПослеСна;
import net.donila.friend.task.Прислушивается;
import net.donila.friend.task.ПроситКусочек;
import net.donila.friend.task.ПроситсяВШахту;
import net.donila.friend.task.ПроситсяДнём;
import net.donila.friend.task.ПроситсяНочью;
import net.donila.friend.task.Разглядывает;
import net.donila.friend.task.Разгрузиться;
import net.donila.friend.task.Разгрузка;
import net.donila.friend.task.Разобрать;
import net.donila.friend.task.РудаВСундук;
import net.donila.friend.task.РудуТебе;
import net.donila.friend.task.СажаетРощу;
import net.donila.friend.task.СаженцыВСундук;
import net.donila.friend.task.СамВШахту;
import net.donila.friend.task.Тушится;
import net.donila.friend.task.УВхода;
import net.donila.friend.task.Уступает;
import net.donila.friend.task.УчитсяКопать;
import net.donila.friend.task.Цветок;
import net.donila.friend.task.Ягоды;

public final class Tasks {
    private static final int BROKEN_TICKS = 600;
    static final Set<String> ВЫКЛЮЧЕНЫ = Set.of("Поесть");
    private final List<Task> all;
    private Task current;
    private Task вытесняет;
    private int broken;

    private Tasks(List<Task> tasks) {
        this.all = new ArrayList<Task>(tasks);
        this.all.sort(Comparator.comparingInt(Task::rank).reversed());
    }

    public static Tasks forBorya() {
        ArrayList<Task> tasks = new ArrayList<Task>(List.of(new Fallen(), new Faint(), new Тушится(), new Fight(), new Foe(), new Замурован(), new Разгрузиться(), new ДомойПешком(), new УчитсяКопать(), new ГрустьОКирке(), new НоваяКирка(), new РудуТебе(), new ПослеСна(), new Уступает(), new Цветок(), new ПоказываетРуду(), new ПодбираетРуду(), new Добывает(), new Прислушивается(), new ОтдаётРуду(), new Разглядывает(), new ИграетСКристаллами(), new Ягоды(), new ДержитРыбу(), new ЗаПодарком(), new Получил(), new Вернуть(), new Инструмент(), new ДержитЦенное(), new Поесть(), new ПроситКусочек(), new ПроситсяВШахту(), new ПроситсяДнём(), new ПроситсяНочью(), new Follow(), new Boom(), new Ashore(), new Fear(), new Sleep(), new Pickup(), new BedCarry(), new Grumble(), new Tell(), new Hide(), new Wood(), new СамВШахту(), new Afar(), new Разобрать(), new Разгрузка(), new РудаВСундук(), new ЗаСаженцами(), new СажаетРощу(), new СаженцыВСундук(), new КопаетКамень(), new Блоки(), new ДелаетВещи(), new HomeIdle(), new УВхода(), new NothingToDo()));
        for (Task нарисованное : Built.all()) {
            if (ВЫКЛЮЧЕНЫ.contains(нарисованное.name())) continue;
            tasks.add(нарисованное);
        }
        return new Tasks(tasks);
    }

    public boolean безДела() {
        return this.current == null || this.current instanceof Follow || this.current instanceof NothingToDo || this.current instanceof HomeIdle || this.current instanceof УВхода || this.current instanceof Блоки;
    }

    public boolean стоитЗаТобой(BoryaEntity who) {
        Follow за;
        Task task = this.current;
        return task instanceof Follow && (за = (Follow)task).стоитРядом(who);
    }

    public boolean ведётВТоннеле(BoryaEntity who) {
        Follow за;
        Task task = this.current;
        return task instanceof Follow && (за = (Follow)task).ведётВТоннеле(who);
    }

    public boolean заТобой() {
        return this.current instanceof Follow;
    }

    public Task current() {
        return this.current;
    }

    public Task вытесняет() {
        return this.вытесняет;
    }

    public String откуда() {
        if (this.current == null) {
            return null;
        }
        String где = this.current.откуда();
        return где != null ? где : this.current.getClass().getSimpleName() + ".claims";
    }

    public String now() {
        if (this.current == null) {
            return "—";
        }
        String doing = this.current.doing();
        return doing.isEmpty() ? this.current.name() : this.current.name() + " · " + doing;
    }

    public void tick(BoryaEntity who) {
        if (this.broken > 0) {
            --this.broken;
            return;
        }
        try {
            this.step(who);
        }
        catch (RuntimeException fault) {
            this.fault(who, fault);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void step(BoryaEntity who) {
        if (who.ordered()) {
            this.drop(who, "приказ человека", true);
            return;
        }
        if (who.fleeing()) {
            this.drop(who, "жар — отходит", true);
            return;
        }
        if (who.выбирается()) {
            this.drop(who, "застрял — выбирается", true);
            return;
        }
        Task ended = null;
        if (this.current != null && this.current.done(who)) {
            ended = this.current;
            this.drop(who, "кончилось само", false);
            who.освободился();
        }
        for (Task task : this.all) {
            if (this.current != null && task.rank() <= this.current.rank()) break;
            if (task == ended || !task.claims(who)) continue;
            if (this.current != null && this.current.держит(who) && task.rank() < 60) break;
            this.вытесняет = task;
            try {
                this.drop(who, "важнее «" + task.name() + "»", true);
            }
            finally {
                this.вытесняет = null;
            }
            this.current = task;
            McFriend.LOGGER.info("Боря: взялся за «{}»", (Object)task.name());
            task.begin(who);
            break;
        }
        if (this.current != null) {
            this.current.tick(who);
        }
    }

    public void прервать(BoryaEntity who, String why) {
        try {
            this.drop(who, why, true);
        }
        catch (RuntimeException fault) {
            this.fault(who, fault);
        }
    }

    private void drop(BoryaEntity who, String why, boolean прервали) {
        if (this.current == null) {
            return;
        }
        Task was = this.current;
        this.current = null;
        McFriend.LOGGER.info("Боря: бросил «{}» — {}", (Object)was.name(), (Object)why);
        if (!(!прервали || was instanceof Foe && this.вытесняет instanceof Fight)) {
            who.bubble().оборвать(was);
        }
        was.end(who);
    }

    private void fault(BoryaEntity who, RuntimeException fault) {
        Task was = this.current;
        this.current = null;
        this.broken = 600;
        McFriend.LOGGER.error("Боря: ДЕЛО УПАЛО{} — дела стоят {} с", was == null ? "" : " в «" + was.name() + "»", 30, fault);
        if (was == null) {
            return;
        }
        who.bubble().оборвать(was);
        try {
            was.end(who);
        }
        catch (RuntimeException again) {
            McFriend.LOGGER.error("Боря: и убрать за делом не вышло", again);
        }
    }
}

