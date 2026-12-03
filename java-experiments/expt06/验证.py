from pathlib import Path
import os,subprocess,tempfile
r=Path(__file__).parent
jdk=Path(os.environ['JAVA_LAB_JDK'])/'bin'
with tempfile.TemporaryDirectory() as out:
 subprocess.run([str(jdk/'javac'),'--release','8','-encoding','UTF-8','-d',out,*map(str,(r/'src').glob('*.java'))],check=True)
 for t,expected in [('07:59:59','打卡异常'),('08:00:00','打卡成功'),('09:00:00','打卡成功'),('09:00:01','打卡异常'),('abc','时间格式错误'),('25:00:00','时间格式错误'),('08:30','时间格式错误')]:
  s=subprocess.check_output([str(jdk/'java'),'-Dfile.encoding=UTF-8','-cp',out,'Test',t],text=True)
  assert expected in s and s.count('本次打卡处理结束。')==1
print('编译、边界、格式和finally检查通过')
