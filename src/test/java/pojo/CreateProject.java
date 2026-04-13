package pojo;

public class CreateProject {

    private String createdBy;
    private String projectName;
    private String status;
    private String teamSize;

    public CreateProject( String projectName,String createdBy, String status, String teamSize2) {
        this.createdBy = createdBy;
        this.projectName = projectName;
        this.status = status;
        this.teamSize = teamSize2;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getStatus() {
        return status;
    }

    public String getTeamSize() {
        return teamSize;
    }

}