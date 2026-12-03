import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

// 打卡业务类：先统一时间格式，再比较是否处于允许范围。
public class Attendance {
    private String start = "08:00:00";
    private String end = "09:00:00";

    public String getStart() { return start; }
    public String getEnd() { return end; }

    public void checkIn(String name, Date now) throws ParseException, MyException {
        if (name == null || name.trim().isEmpty() || now == null) {
            throw new IllegalArgumentException("姓名和时间不能为空");
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        simpleDateFormat.setLenient(false);

        String timeText = simpleDateFormat.format(now);
        // 三个时间都只解析时分秒，采用相同的日期基准。
        Date time = simpleDateFormat.parse(timeText);
        Date startTime = simpleDateFormat.parse(start);
        Date endTime = simpleDateFormat.parse(end);

        if (time.before(startTime) || time.after(endTime)) {
            throw new MyException(name + "在" + timeText + "打卡失败，不在规定范围内");
        }
        System.out.println(name + "在" + timeText + "打卡成功！");
    }
}
