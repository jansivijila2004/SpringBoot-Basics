package model;

public class Feed {
	private String comment;
    private Integer rating;
 
	public int getRating() {
		return rating != null ? rating : 3;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public String getComment() {
		return comment != null ? comment : "No Comments provide";
	}
	public void setComment(String comment) {
		this.comment = comment;
	}

}
