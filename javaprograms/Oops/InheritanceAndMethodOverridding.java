package Oops;
class Employee{
    String name;
    double baseSalary;
    Employee(String name,double baseSalary){
        this.name=name;
        this.baseSalary=baseSalary;
    }
    double calculateSalary(){
        return baseSalary;
    }
}
class Manager extends Employee{
    double bonus;
    Manager(String name,double baseSalary, double bonus){
        super(name, baseSalary);
        this.bonus=bonus;
    }
    @Override
    double calculateSalary(){
        return baseSalary+bonus;
    }
}
class Developer extends Employee{
    double OverTime;
    double rate;
    Developer(String name,double baseSalary, double OverTime, double rate){
        super(name, baseSalary);
        this.OverTime=OverTime;
        this.rate=rate;
    }

    @Override
    double calculateSalary() {
        return baseSalary+(OverTime*rate);
    }
}

public class InheritanceAndMethodOverridding {
    public static  void main(String[] args){
        Manager m=new Manager("Prasanna",3000,2000);
        Developer d=new Developer("Sadhvi",50000,5,3000);
        System.out.println(m.calculateSalary());
        System.out.println(d.calculateSalary());
    }
}
