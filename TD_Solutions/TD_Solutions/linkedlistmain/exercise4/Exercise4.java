public class Exercise4 {
    public static void main(String[] args) {
        MyTimeList list = new MyTimeList();
        list.add(new MyTime(9, 45, 0));
        list.add(new MyTime(7, 30, 0));
        list.add(new MyTime(10, 15, 20));
        list.add(new MyTime(9, 45, 0));
        list.add(new MyTime(14, 0, 0));
        list.add(new MyTime(8, 0, 0));
        list.add(new MyTime(9, 45, 0));

        list.display();
        System.out.println("Nodes between 8h and 11h: " + list.countMorning());   // 5

        list.deleteNineFortyFive();
        System.out.println("After deleting 9:45:");
        list.display();
    }
}
