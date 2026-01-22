package bd.edu.seu.doctors_point.model;

public class Assistant {
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private  String name ;
    private  String mobile ;

    private String doctors;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    @Override
    public String toString() {
        return "Assistant{" +
                "name='" + name + '\'' +
                ", mobile='" + mobile + '\'' +
                ", doctors='" + doctors + '\'' +
                '}';
    }
    public String getDoctors() {
        return doctors;
    }

    public void setDoctors(String doctors) {
        this.doctors = doctors;
    }

    public Assistant(int id, String name, String mobile, String doctors) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.doctors = doctors;
    }

    public Assistant() {
    }
}
