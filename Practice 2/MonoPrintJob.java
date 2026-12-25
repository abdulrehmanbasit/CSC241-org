public class MonoPrintJob extends PrintJob{
	

	public MonoPrintJob(String jobId, String documentName ,int pages){
		super(jobId,documentName,pages);
	}
	@Override
	public String getType(){
		return "B&W";

	}
	@Override
	public int getCharge(){
		return 5 * getPages();
	}



}