package org.kirill.chapter_1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OverlapChecker {

    public static class Event {
        private final int start;
        private final int end;

        public Event(int start, int end) {
            this.start = start;
            this.end = end;
        }

        public int start() {
            return start;
        }

        public int end() {
            return end;
        }
    }

    public static boolean hasOverlap(List<Event> events) {
        events.sort(Comparator.comparingInt(Event::start));

        for (int i = 0; i < events.size() - 1; i++) {
            if (events.get(i).end() > events.get(i + 1).start()) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        List<Event> events = List.of(
                new Event(1, 3),
                new Event(5, 7),
                new Event(2, 6)
        );

        System.out.println(hasOverlap(new ArrayList<>(events))); // true
    }
}
