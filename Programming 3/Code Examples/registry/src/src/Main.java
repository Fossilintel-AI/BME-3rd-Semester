public class Main {
    static public void main(String[] args) {

        // 1st example: creating students and teachers
        Student s1 = new Student("John Doe", "1A2B3C", 1996);
        Teacher t1 = new Teacher("Sue Yu", "Q1W2E3", 1973);
        //Person  p1 = new Person("Alice Cooper", "XXX111", 1998);

        Person p2 = s1;
        Person p3 = t1;

        System.out.println(s1); //John Doe (1A2B3C), 1996, 0.0, 0
        System.out.println(t1); //Sue Yu (Q1W2E3), 1973, assis...
        //System.out.println(p1); //Alice Cooper (XXX111), 1998
        System.out.println(p2); //John Doe (1A2B3C), 1996, 0.0, 0
        System.out.println(p3); //Sue Yu (Q1W2E3), 1973, assis...

        // 2nd example: exceptions
        Course c = new Course("Linux development", "BMEVIIIZZ00", 24);
        Teacher t = new Teacher("Linus Torvalds", "VSTGBL", 1975);
        c.setTeacher(t);
        try {
            c.addStudent(new Student("Alice Neighbour", "LTZRN0",1996));
            c.addStudent(new Student("Bob Bobson", "BRN123",1996));
            c.addStudent(new Student("Charles Magne", "HRVDTV",1995));
        } catch (Exception e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
        }


    }
}
