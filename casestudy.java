public class casestudy {
    public static void main(String[] args) {
        
    }
}

//ange
class Employee{ 
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName(){
        return this.name;
    }

    public int getid(){
        return this.id;
    }

    //eto ung i-ooverride
    public double calculateSalary(){
        return 0;
    }
}
//write here next