package LAB06;

public class AthleteBeing implements Behavior, Comparable{
    String name;
    int salary;
    int numberMedal;
    static int number_of_athlete = 0;
    public AthleteBeing(String name,int salary){
        this.name = name;
        this.salary = salary;
        this.numberMedal = numberMedal;
        this.number_of_athlete++;
    }

    @Override
    public String tellName(){
        return name;
    }

    @Override
    public int tellSalary(){
        return salary;
    }

    @Override
    public int medal(int actualMedal){
        return this.numberMedal = actualMedal;}
    public static int getNumberAthlete(){
        return number_of_athlete;}

    public String toString(){
        return "Name : "+ this.name + ",Salary : "+ this.salary + ",Medal : "+this.numberMedal;}

    @Override
    public int compareTo(Object obj_in) {
        AthleteBeing Athlete = (AthleteBeing) obj_in;
        if (this.name.equalsIgnoreCase(Athlete.name) && this.numberMedal == Athlete.numberMedal) {
            return 10;
        } else if (this.numberMedal == Athlete.numberMedal) {
            return 0;
        } else if (this.numberMedal != Athlete.numberMedal && this.numberMedal < Athlete.numberMedal) {
            return -1;
        } else if (this.numberMedal != Athlete.numberMedal && this.numberMedal > Athlete.numberMedal) {
            return 1;
        } return 0;}
    public String comparePeople(AthleteBeing obj_in){
        if(compareTo(obj_in)==10){
            return this.name+" and "+obj_in.name+" are the same persons";}
            else if(compareTo(obj_in)==0){
                return this.name + " and "+ obj_in.name + " have the same number of medals";}
            else if(compareTo(obj_in)==-1){
                return this.name + "has less number of medals than "+ obj_in.name;}
            else if(compareTo(obj_in)==1){
            return this.name + "has more number of medals than" + obj_in.name;}

        return null;
    }
    }




