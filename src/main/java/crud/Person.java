package crud;

public class Person {

    private String name;
    private Integer age;

    public void setName(String name){
        this.name = name;
    }

    public void setAge(Integer age){
        this.age = age;
    }

    public Integer getAge(){
        return this.age;
    }


    public String getName(){
        return this.name;
    }
}
