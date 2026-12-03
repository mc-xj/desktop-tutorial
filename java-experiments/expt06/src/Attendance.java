import java.time.LocalTime;

// 业务类只负责保存打卡范围和判断是否允许打卡。
public class Attendance {
    private final LocalTime start;
    private final LocalTime end;

    public Attendance() {
        this(LocalTime.of(8, 0), LocalTime.of(9, 0));
    }

    public Attendance(LocalTime start, LocalTime end) {
        if (start == null || end == null || start.isAfter(end)) {
            throw new IllegalArgumentException("请设置同一天内有效的打卡范围");
        }
        this.start = start;
        this.end = end;
    }

    public LocalTime getStart() { return start; }
    public LocalTime getEnd() { return end; }

    public void checkIn(String name, LocalTime time) throws MyException {
        if (name == null || name.trim().isEmpty() || time == null) {
            throw new IllegalArgumentException("姓名不能为空，时间不能为空");
        }
        if (time.isBefore(start) || time.isAfter(end)) {
            throw new MyException(name + "在" + time + "打卡失败，不在规定范围内");
        }
        System.out.println(name + "在" + time + "打卡成功！");
    }
}
