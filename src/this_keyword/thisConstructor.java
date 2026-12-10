package this_keyword;
/*
    # if instance and parameter constructor have same name
    # then we distinguish by using this key word in side constructor
 */
public class thisConstructor {
    // instance Variable
    int age = 100;
    int eid;

    // creating class constructor

    public thisConstructor(int age, int eid) {
        this.age = age;
        this.eid = eid;
    }

    static void main(String[] args) {
        thisVariable obj = new thisVariable();
        obj.age = 100;
        obj.eid = 200;
        System.out.println(obj.age);
        System.out.println(obj.eid);
    }
}
