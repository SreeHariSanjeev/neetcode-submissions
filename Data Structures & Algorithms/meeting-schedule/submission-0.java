/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {


        int n = intervals.size();
        List<Integer> starts = intervals.stream().map(i ->i.start).collect(Collectors.toList());

        List<Integer> ends = intervals.stream().map(i ->i.end).collect(Collectors.toList());

    Collections.sort(starts);
    Collections.sort(ends);
    // [0, 5, 15]
    // [10, 20, 40]

    //[0, 5]
    //[4, 10]

    //[0, 5, 10]
    //[40, 50, 60]

    int total = 0, count = 0;
    for(int ptr1 = 0, ptr2 = 0; ptr1<n && ptr2<n; ){

        int st = starts.get(ptr1);
        int en = ends.get(ptr2);
        if(st < en)
        {
            ptr1++;
            count++;
        }
        else
        {
            count--;
            ptr2++;
        }
        if(count>1)
        {
            return false;
        }
    }
    return true;

    }
}
