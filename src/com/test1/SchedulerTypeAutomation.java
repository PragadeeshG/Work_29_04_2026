package com.test1;

public class SchedulerTypeAutomation {
	private String jobsCode;
	private String jobsType;
	private String isManualProcess;
	private String manualPipelinesOwner;
	private boolean requirementsAllocated;
	private Integer productOwner;
	private boolean businessCritical;
	private String criticalityLevel;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public SchedulerTypeAutomation() {

	}

	public SchedulerTypeAutomation(String jobsCode, String jobsType, String isManualProcess,
			String manualPipelinesOwner, boolean requirementsAllocated, Integer productOwner, boolean businessCritical,
			String criticalityLevel, String creationDate, String modifiedDate, String entityState) {
		super();
		this.jobsCode = jobsCode;
		this.jobsType = jobsType;
		this.isManualProcess = isManualProcess;
		this.manualPipelinesOwner = manualPipelinesOwner;
		this.requirementsAllocated = requirementsAllocated;
		this.productOwner = productOwner;
		this.businessCritical = businessCritical;
		this.criticalityLevel = criticalityLevel;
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

	public String getJobsType() {
		return jobsType;
	}

	public void setJobsType(String jobsType) {
		this.jobsType = jobsType;
	}

	public String getIsManualProcess() {
		return isManualProcess;
	}

	public void setIsManualProcess(String isManualProcess) {
		this.isManualProcess = isManualProcess;
	}

	public String getManualPipelinesOwner() {
		return manualPipelinesOwner;
	}

	public void setManualPipelinesOwner(String manualPipelinesOwner) {
		this.manualPipelinesOwner = manualPipelinesOwner;
	}

	public boolean isRequirementsAllocated() {
		return requirementsAllocated;
	}

	public void setRequirementsAllocated(boolean requirementsAllocated) {
		this.requirementsAllocated = requirementsAllocated;
	}

	public Integer getProductOwner() {
		return productOwner;
	}

	public void setProductOwner(Integer productOwner) {
		this.productOwner = productOwner;
	}

	public boolean isBusinessCritical() {
		return businessCritical;
	}

	public void setBusinessCritical(boolean businessCritical) {
		this.businessCritical = businessCritical;
	}

	public String getCriticalityLevel() {
		return criticalityLevel;
	}

	public void setCriticalityLevel(String criticalityLevel) {
		this.criticalityLevel = criticalityLevel;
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
