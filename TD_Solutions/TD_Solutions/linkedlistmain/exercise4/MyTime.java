// ===================== Exercise 4 : MyTime + linked list =====================

// a) header of the class + compareTo
class MyTime implements Comparable<MyTime> {
    private int hour;      // 0..23
    private int minute;
    private int second;

    public MyTime(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public int getHour()   { return hour; }
    public int getMinute() { return minute; }
    public int getSecond() { return second; }

    public String toString() { return hour + ":" + minute + ":" + second; }

    // < 0 : this is earlier | 0 : same time | > 0 : this is later
    @Override
    public int compareTo(MyTime other) {
        if (this.hour != other.hour)     return Integer.compare(this.hour, other.hour);
        if (this.minute != other.minute) return Integer.compare(this.minute, other.minute);
        return Integer.compare(this.second, other.second);
    }
}
