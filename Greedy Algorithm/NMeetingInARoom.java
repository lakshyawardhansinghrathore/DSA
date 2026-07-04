import java.util.*;

public class NMeetingInARoom {

    static class Meeting {
        int start, end, index;

        Meeting(int start, int end, int index) {
            this.start = start;
            this.end = end;
            this.index = index;
        }
    }

    public static void main(String[] args) {
        int n = 6;
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] end = {2, 4, 5, 7, 9, 9};

        System.out.println(meeting(n, start, end));
    }

    public static List<Integer> meeting(int n, int[] start, int[] end) {

        List<Meeting> meetings = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            meetings.add(new Meeting(start[i], end[i], i + 1));
        }

        Collections.sort(meetings, (a, b) -> {
            if (a.end == b.end)
                return a.index - b.index;
            return a.end - b.end;
        });

        List<Integer> result = new ArrayList<>();

        result.add(meetings.get(0).index);
        int lastEnd = meetings.get(0).end;

        for (int i = 1; i < n; i++) {
            if (meetings.get(i).start > lastEnd) {
                result.add(meetings.get(i).index);
                lastEnd = meetings.get(i).end;
            }
        }

        return result;
    }
}