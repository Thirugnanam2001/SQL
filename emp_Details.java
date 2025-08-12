package hibernate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
class emp_Details{
    @Id
    private int empcode;
    private String empname;
    private int empage;
    private int esalary;

    public void upload(int empcode,String empname,int empage,int esalary) {
        this.empcode = empcode;
        this.esalary = esalary;
        this.empname = empname;
        this.empage = empage;
    }

    public int getEmpcode() {
        return empcode;
    }
    public void setEmpcode(int empcode) {
        this.empcode = empcode;
    }
    public int getEsalary() {
        return esalary;
    }
    public void setEsalary(int esalary) {
        this.esalary = esalary;
    }
    public int getEmpage() {
        return empage;
    }
    public void setEmpage(int empage) {
        this.empage = empage;
    }
    public String getEmpname() {
        return empname;
    }
    public void setEmpname(String empname) {
        this.empname = empname;
    }
}