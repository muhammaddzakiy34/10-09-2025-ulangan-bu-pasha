public class teacher {
    private String subject;
    private String name;
    private double salary;
    private int age;

    // Constructor
    public teacher() {}

    public teacher(String name, String subject, double salary, int age) {
        this.name = name;
        this.subject = subject;
        this.salary = salary;
        this.age = age;
    }

    // Getter dan Setter
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary tidak boleh negatif!");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 20) {  // validasi sederhana
            this.age = age;
        } else {
            System.out.println("Usia minimal 21 tahun untuk menjadi guru!");
        }
    }

    // Method tambahan
    public void naikGaji(double persen) {
        if (persen > 0) {
            salary += salary * persen / 100;
            System.out.println("Gaji naik " + persen + "%, total gaji baru: " + salary);
        }
    }

    public void print() {
        System.out.println("Name   : " + name);
        System.out.println("Subject: " + subject);
        System.out.println("Salary : " + salary);
        System.out.println("Age    : " + age);
    }
}