import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

// 运行入口：使用当前时间，也可以用参数测试不同时间。
public class Test {
    public static void main(String[] args) {
        String name = "小明";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        simpleDateFormat.setLenient(false);

        try {
            Attendance attendance = new Attendance();
            if (args.length > 2) {
                throw new IllegalArgumentException("参数格式：时间 姓名，例如 08:30:00 小明");
            }
            Date now = new Date();
            if (args.length >= 1) {
                now = simpleDateFormat.parse(args[0]);
                // 格式化后核对，拒绝多余字符或缺少秒的输入。
                if (!simpleDateFormat.format(now).equals(args[0])) {
                    throw new ParseException("时间格式应为HH:mm:ss", 0);
                }
            }
            if (args.length == 2) {
                name = args[1];
            }
            System.out.println("允许打卡：" + simpleDateFormat.format(attendance.getStart())
                    + "～" + simpleDateFormat.format(attendance.getEnd()) + "（含端点）");
            System.out.println("本次时间：" + simpleDateFormat.format(now));
            attendance.checkIn(name, now);
        } catch (ParseException e) {
            System.out.println("时间格式错误，请使用08:30:00这样的时间。");
        } catch (MyException e) {
            System.out.println("打卡异常：" + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("输入错误：" + e.getMessage());
        } finally {
            System.out.println("本次打卡处理结束。");
        }
    }
}
