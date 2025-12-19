package com.company.issuetracker.model;

public class Bug {
	
	private int bugId;
	private String title;
	private String description;
	private String assignedTo;
	private BugStatus status;
	
	//Constructor:
	public Bug(int bugId, String title, String description) {
		super();
		this.bugId = bugId;
		this.title = title;
		this.description = description;
		this.assignedTo = "Not Assigned";
		this.status = BugStatus.OPEN;
	}

	//Getter-Setter:
	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public BugStatus getStatus() {
		return status;
	}

	public void setStatus(BugStatus status) {
		this.status = status;
	}

	public int getBugId() {
		return bugId;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}
	
	public void displayBug() {
		System.out.println(
				bugId + " | " +
						title + " | " +
						status + " | Assigned To: " +
						assignedTo		
				);

	}
	
}
