package responsibility;

public class Test {
    public static void main(String[] args) {
        Leader a = new Director("张三");
        Leader b = new Manager("李四");
        Leader c = new GeneralManager("王五");
        Leader b2 = new ViceGeneralManager("赵六");
        //组织责任链对象
        a.setNextLeader(b);
        b.setNextLeader(b2);
        b2.setNextLeader(c);
        //开始请假操作
        LeaveRequest req = new LeaveRequest("TOM",15,"回英国老家探亲");
        a.handleRequest(req);
    }
}
