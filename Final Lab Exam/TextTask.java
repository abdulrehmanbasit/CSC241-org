public abstract class TextTask extends InferenceTask{
	private int textLevel;

	public TextTask(String taskId, String modelName, int items,int textLevel){
		super(taskId,modelName, items);
		this.textLevel=textLevel;
		}
	public String getType(){
		return "Type";
	}
	public int getLevel(){
		return textLevel;
	}
	public int getCredits(){
		return 2*getItems()*textLevel+5;
	}




}