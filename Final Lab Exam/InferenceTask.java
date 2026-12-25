import java.io.Serializable;
//import java.util.Comparator;




public abstract class InferenceTask implements Serializable/*,Comparator*/{
	private String taskId;
	private String modelName;
	private int items;

	public InferenceTask(String taskId, String modelName, int items){
		this.taskId=taskId;
		this.modelName = modelName;
		this.items = items;

	}
	public String getTaskId(){
		return taskId;
	} 
	public int getItems(){
		return items;
	} 

	public abstract String getType();
	public abstract int getLevel();
	public abstract int getCredits();

	//public int compareTo(){
	//	return getCredits()compareTo()getCredits();
	//}

	public String toString(){
	
		return taskId +"|"+modelName+"|"+ items +"|"; 

	}






}