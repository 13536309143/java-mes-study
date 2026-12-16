package test1;

public class test {
    public static void main(String[] args) {
        // 创建老师的对象
        teacher t = new teacher();

        // 赋值
        t.name = "阿玮";
        t.age = 18;

        // 获取老师的信息并打印在控制台上
        System.out.println(t.name);
        System.out.println(t.age);

        // 相当于让老师去干活
        t.teach();
        t.eat();
        t.sleep();
        // 注：图片底部截断，此处原图可能还有调用 t.teach() 等方法的代码
    }
}
