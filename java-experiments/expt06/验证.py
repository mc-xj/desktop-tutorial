from pathlib import Path
import os, subprocess, tempfile
r=Path(__file__).parent
jdk=Path(os.environ['JAVA_LAB_JDK'])/'bin'
def run(cmd):
 p=subprocess.run(cmd,capture_output=True,text=True,encoding='utf-8',timeout=20)
 if p.returncode:raise RuntimeError(p.stderr)
 return p.stdout
with tempfile.TemporaryDirectory() as out:
 assert len(list((r/'src').glob('*.java')))==3
 run([str(jdk/'javac'),'--release','8','-encoding','UTF-8','-d',out,*map(str,(r/'src').glob('*.java'))])
 cases=[(['07:59:59'],'打卡异常'),(['08:00:00'],'打卡成功'),(['08:30:00','小红'],'小红在08:30打卡成功'),(['09:00:00'],'打卡成功'),(['09:00:01'],'打卡异常'),(['abc'],'时间格式错误'),(['25:00:00'],'时间格式错误'),(['08:30:00',' '],'输入错误'),(['08:30','小明','多余'],'输入错误'),([],'本次时间')]
 for args,expected in cases:
  s=run([str(jdk/'java'),'-Dfile.encoding=UTF-8','-cp',out,'Test',*args])
  assert expected in s
  assert s.count('本次打卡处理结束。')==1
  if expected=='打卡异常':assert '打卡成功' not in s
 source=Path(out)/'Check.java'
 source.write_text('''import java.time.LocalTime;
public class Check {
 public static void main(String[] args) {
  Attendance a=new Attendance(LocalTime.of(7,30),LocalTime.of(9,0));
  a.checkIn("测试",LocalTime.of(7,30));
  try {a.checkIn("测试",LocalTime.of(7,29));throw new AssertionError();}
  catch(MyException expected) {}
  try {new Attendance(LocalTime.of(9,0),LocalTime.of(8,0));throw new AssertionError();}
  catch(IllegalArgumentException expected) {}
 }
}''')
 run([str(jdk/'javac'),'--release','8','-encoding','UTF-8','-cp',out,'-d',out,str(source)])
 run([str(jdk/'java'),'-cp',out,'Check'])
print('三类结构、Java 8编译、10种输入、时间边界、finally及可配置范围检查通过。')
