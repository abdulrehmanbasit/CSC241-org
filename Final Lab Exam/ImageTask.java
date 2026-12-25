public abstract class ImageTask extends InferenceTask{
	private int imageLevel;
	
	public ImageTask(String taskId, String modelName, int items,int imageLevel){
			super(taskId,modelName, items);
			this.imageLevel=imageLevel;
	}	


	public String getType(){
		return "Type";
	}
	public int getLevel(){
		return imageLevel;
	}
	public int getCredits(){
		return 4*getItems()*imageLevel+10;
	}





}