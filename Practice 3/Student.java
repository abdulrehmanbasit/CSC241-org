public class Student{
	
	private String name;
	private String regNo;
	private String Subject;
	private double obtainedMarks;
	private double totalMarks;

	public Student(String name,String regNo,String Subject,double obtainedMarks,double totalMarks){
		this.name = name;
		this.regNo= regNo;
		this.Subject = Subject;
		this.obtainedMarks = obtainedMarks;
		this.totalMarks = totalMarks;

		}

	public double calculatePercentage(){
		
		double percentage  = (obtainedMarks/totalMarks)*100;
		return percentage;
		}
public String getGrade() {

    double percentage = calculatePercentage();

    if (percentage >= 85)
        return "A";
    else if (percentage >= 75)
        return "B";
    else if (percentage >= 65)
        return "C";
    else if (percentage >= 50)
        return "D";
    else
        return "F";
}




}