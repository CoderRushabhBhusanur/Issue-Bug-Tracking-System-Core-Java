package com.company.issuetracker.service;

import java.util.ArrayList;
import java.util.List;

import com.company.issuetracker.model.Bug;
import com.company.issuetracker.model.BugStatus;

public class BugService {
	
	private List<Bug> bugList = new ArrayList<>();
	
	public void addBug(Bug bug) {
		bugList.add(bug);
		System.out.println("Bug added Succesfully!!");
	}
	
	public void viewAllBugs() {
		if(bugList.isEmpty()) {
			System.out.println("no bugs found");
			return;
		}
		
		for(Bug bug : bugList) {
			bug.displayBug();
		}
	}
	
	public void updateBugStatus(int bugId, BugStatus status) {
		for(Bug bug : bugList) {
			if ( bug.getBugId() == bugId) {
				bug.setStatus(status);
				System.out.println("Bug status updated");
				return;
			}
			System.out.println("Bug not found");
		}
	}	
		public void assignBug(int bugId, String name) {
			for( Bug bug : bugList) {
				if( bug.getBugId() == bugId) {
					bug.setAssignedTo(name);
					System.out.println("Bug assigned successfully");
					return;
				}
			}
			System.out.println("Bug not found");
		}
		
		public void deleteBug(int bugId) {
			for(Bug bug : bugList) {
				if(bug.getBugId() == bugId) {
					bugList.remove(bug);
					System.out.println("Bug deleted.");
					return;
				}
			}
			System.out.println("Bug not found.");
		}
}
