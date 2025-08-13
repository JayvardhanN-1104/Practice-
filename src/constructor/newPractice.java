package constructor;
class Students{
    String name;
    int rollNo;
    int marks1,marks2,marks3;
    int total;
    char grade;

    public Students(String name,int rollno,int m1,int m2,int m3) {
        this.name = name;
        this.rollNo = rollno;
        this.marks1 = m1;
        this.marks2 = m2;
        this.marks3 = m3;
    }

        void calculate () {
            total = marks1 + marks2 + marks3;
            if (total >= 270) {
                grade = 'A';
            } else if (total >= 210) {
                grade = 'B';

            } else {
                grade = 'C';

            }
        }
        void showDetails () {
            System.out.println("Name :" + name);
            System.out.println("Roll No. : " + rollNo);
            System.out.println("Total Marks :" + total);
            System.out.println("Grade :" + grade);
        }

}

public class newPractice {
    public static void main(String[] args) {
        Students s = new Students("Jay", 1104, 68, 58, 50);
        s.calculate();
        s.showDetails();
    }

}
