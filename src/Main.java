abstract class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    abstract void work();
    abstract void introduce();
}

interface Reportable {
    void generateReport();
}

interface Trainable {
    void attendTraining();
}

class Developer extends Employee implements Trainable {
    String programmingLanguage;

    Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    void work() {
        System.out.println(name + " пишет код на " + programmingLanguage);
    }

    @Override
    void introduce() {
        System.out.println("Я разработчик " + name + ", моя зарплата " + salary);
    }

    @Override
    public void attendTraining() {
        System.out.println(name + " проходит обучение по языку " + programmingLanguage);
    }
}

class Manager extends Employee implements Reportable {
    int teamSize;

    Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    @Override
    void work() {
        System.out.println(name + " управляет командой из " + teamSize + " человек");
    }

    @Override
    void introduce() {
        System.out.println("Я менеджер " + name + ", моя зарплата " + salary);
    }

    @Override
    public void generateReport() {
        System.out.println(name + " создает отчет о работе команды");
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Developer("Дария", 350000, "Java");
        Employee e2 = new Manager("Ерлан", 500000, 5);

        e1.introduce();
        e1.work();
        ((Developer)e1).attendTraining();

        e2.introduce();
        e2.work();
        ((Manager)e2).generateReport(); 
    }
}
