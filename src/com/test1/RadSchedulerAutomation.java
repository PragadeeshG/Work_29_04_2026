package com.test1;

public class RadSchedulerAutomation {
	private String jobsCode;
	private String isAutomationApplicable;
	private String requirementsWorkitemURL;
	private String poApproved;
	private String inlineWithManualFlow;
	private boolean trestStrategyUploaded;
	private String testStrategyUrl;
	private String testEvidenceUrl;
	private String deploymentMode;
	private String liveDate;
	private String affectedCountries;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public RadSchedulerAutomation() {

	}

	public RadSchedulerAutomation(String jobsCode, String isAutomationApplicable, String requirementsWorkitemURL,
			String poApproved, String inlineWithManualFlow, boolean trestStrategyUploaded, String testStrategyUrl,
			String testEvidenceUrl, String deploymentMode, String liveDate, String affectedCountries,
			String creationDate, String modifiedDate, String entityState) {
		super();
		this.jobsCode = jobsCode;
		this.isAutomationApplicable = isAutomationApplicable;
		this.requirementsWorkitemURL = requirementsWorkitemURL;
		this.poApproved = poApproved;
		this.inlineWithManualFlow = inlineWithManualFlow;
		this.trestStrategyUploaded = trestStrategyUploaded;
		this.testStrategyUrl = testStrategyUrl;
		this.testEvidenceUrl = testEvidenceUrl;
		this.deploymentMode = deploymentMode;
		this.liveDate = liveDate;
		this.affectedCountries = affectedCountries;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public String getJobsCode() {
		return jobsCode;
	}

	public void setJobsCode(String jobsCode) {
		this.jobsCode = jobsCode;
	}

	public String getIsAutomationApplicable() {
		return isAutomationApplicable;
	}

	public void setIsAutomationApplicable(String isAutomationApplicable) {
		this.isAutomationApplicable = isAutomationApplicable;
	}

	public String getRequirementsWorkitemURL() {
		return requirementsWorkitemURL;
	}

	public void setRequirementsWorkitemURL(String requirementsWorkitemURL) {
		this.requirementsWorkitemURL = requirementsWorkitemURL;
	}

	public String getPoApproved() {
		return poApproved;
	}

	public void setPoApproved(String poApproved) {
		this.poApproved = poApproved;
	}

	public String getInlineWithManualFlow() {
		return inlineWithManualFlow;
	}

	public void setInlineWithManualFlow(String inlineWithManualFlow) {
		this.inlineWithManualFlow = inlineWithManualFlow;
	}

	public boolean isTrestStrategyUploaded() {
		return trestStrategyUploaded;
	}

	public void setTrestStrategyUploaded(boolean trestStrategyUploaded) {
		this.trestStrategyUploaded = trestStrategyUploaded;
	}

	public String getTestStrategyUrl() {
		return testStrategyUrl;
	}

	public void setTestStrategyUrl(String testStrategyUrl) {
		this.testStrategyUrl = testStrategyUrl;
	}

	public String getTestEvidenceUrl() {
		return testEvidenceUrl;
	}

	public void setTestEvidenceUrl(String testEvidenceUrl) {
		this.testEvidenceUrl = testEvidenceUrl;
	}

	public String getDeploymentMode() {
		return deploymentMode;
	}

	public void setDeploymentMode(String deploymentMode) {
		this.deploymentMode = deploymentMode;
	}

	public String getLiveDate() {
		return liveDate;
	}

	public void setLiveDate(String liveDate) {
		this.liveDate = liveDate;
	}

	public String getAffectedCountries() {
		return affectedCountries;
	}

	public void setAffectedCountries(String affectedCountries) {
		this.affectedCountries = affectedCountries;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
