class Student1{
    String id;
    public Student1(String id){
        this.id=id;
    }
}
public class Ls2 {
    public static void main(String[] args) {
        // bien kieu ngyen thuy
        int a = 10;
        int b = a;
        // luc nay a=10,b=10, b co ban sao rieng, a va b la 2 o nhp khac nhau
        System.out.println("a=" +a);
        System.out.println("b=" +b);
        a = 20;
        // a=20,b=10
        System.out.println("a=" +a);
        System.out.println("b=" +b);

        // bien tham chieu
        Student1 s1 = new Student1("SV1");
        Student1 s2 = s1;// khong tao object moi ma copy dia chi cua s1 sang s2
        // s1,s2 cung tro toi object Student1
        System.out.println("s1=" +s1.id);
        System.out.println("s2=" +s2.id);
        s1.id = "SV2";
        // vi cung tro toi 1 object nen thay doi s1 thi s2 cung thay thay doi
        System.out.println("s1=" +s1.id);
        System.out.println("s2=" +s2.id);
    }
}
