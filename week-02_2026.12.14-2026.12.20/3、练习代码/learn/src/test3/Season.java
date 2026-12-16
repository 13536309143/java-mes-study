package test3;

public enum Season {

    // 枚举项必须放第一行，多个用逗号隔开，最后用分号结束
    SPRING("春天", "春暖花开"),
    SUMMER("夏天", "夏日炎炎"),
    AUTUMN("秋天", "秋高气爽"),
    WINTER("冬天", "冰天雪地");

    // 属性
    private final String name;
    private final String desc;

    // 构造方法：必须是 private（不写也默认私有）
    private Season(String name, String desc) {
        this.name = name;
        this.desc = desc;
    }

    // 行为
    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public void show() {
        System.out.println(name + "：" + desc);
    }
}
