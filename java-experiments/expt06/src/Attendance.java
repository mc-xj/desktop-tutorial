import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

// 业务类只负责保存打卡范围和判断是否允许打卡。
public class Attendance {
    private final Date start;
    private final Date end;

    public Attendance() throws ParseException {
        this("08:00:00", "09:00:00");
    }

    public Attendance(String start, String end) throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        simpleDateFormat.setLenient(false);
        if (start == null || end == null) {
            throw new IllegalArgumentException("请设置同一天内有效的打卡范围");
        }
        Date startTime = simpleDateFormat.parse(start);
        Date endTime = simpleDateFormat.parse(end);
        if (!simpleDateFormat.format(startTime).equals(start)
                || !simpleDateFormat.format(endTime).equals(end)
                || startTime.after(endTime)) {
            throw new IllegalArgumentException("请设置同一天内有效的打卡范围");
        }
        this.start = startTime;
        this.end = endTime;
    }

    public Date getStart() { return new Date(start.getTime()); }
    public Date getEnd() { return new Date(end.getTime()); }

    public void checkIn(String name, Date time) throws ParseException, MyException {
        if (name == null || name.trim().isEmpty() || time == null) {
            throw new IllegalArgumentException("姓名不能为空，时间不能为空");
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        simpleDateFormat.setLenient(false);
        String timeText = simpleDateFormat.format(time);
        // 将打卡时间与范围统一到相同日期基准，再比较时分秒。
        Date checkTime = simpleDateFormat.parse(timeText);
        if (checkTime.before(start) || checkTime.after(end)) {
            throw new MyException(name + "在" + timeText + "打卡失败，不在规定范围内");
        }
        System.out.println(name + "在" + timeText + "打卡成功！");
    }
}
