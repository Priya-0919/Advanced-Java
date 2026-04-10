package capjava;

import java.util.ArrayList;
import java.util.List;

public class mock1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[][] logs= {{"01-01-2023","14:00","ERROR","failed"},{"01-01-2023","15:00","INFO","established"},{"01-01-2022","01:30","ERROR","failed"}};
		//for(String[] ls1:logs)
		
		List<LogItem> ls=processLogs(logs);

		System.out.println(ls);
		
		}
	public static List<LogItem> processLogs(String[][] logs){
         ArrayList<LogItem> ls=new ArrayList<>();
	
		for(int i=0;i<logs.length;i++) {
			if(logs[i][2].equals("ERROR")|| logs[i][2].equals("CRITICAL")) {
		String[] date=logs[i][0].split("-");
		int day=Integer.parseInt(date[0]);
		int month=Integer.parseInt(date[1]);
		int yr=Integer.parseInt(date[2]);
		
		String[] time=logs[i][1].split(":");
		int hr=Integer.parseInt(time[0]);
		int min=Integer.parseInt(time[1]);
		
		LogItem l=new LogItem(day,month,yr,hr,min,index);
		ls.add(l);
		}
		}
		
		return ls;
	}
	static class LogItem implements Comparable<LogItem>{
	    int day;
		int month;
		int yr;
		int hr;
		int min;
		int index;
		
		LogItem(int day,int month, int yr, int hr, int min,int index){
			this.day=day;
			this.month=month;
			this.yr=yr;
			this.hr=hr;
			this.min=min;
		}
		public String toString() {
			return day+","+month+","+yr+","+hr+","+min;
		}
		public int compareTo(LogItem other) {
			if(this.yr!=other.yr) {
				return this.yr-other.yr;
			}
			if(this.month!=other.month) {
				return this.month-other.month;
			}
			if(this.day!=other.day) {
				return this.day-other.day;
			}
			if(this.hr!=other.hr) {
				return this.hr-other.hr;
			}
			if(this.min!=other.min) {
				return this.min-other.min;
			}
			return this.index=other.index;
			
		}
	}

}
