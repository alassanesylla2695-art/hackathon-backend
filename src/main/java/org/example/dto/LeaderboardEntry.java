package org.example.dto;

public class LeaderboardEntry {
    private Long teamId;
    private String teamName;
    private String projectTitle;
    private double averageScore;
    private int rank;

    public LeaderboardEntry(Long teamId, String teamName, String projectTitle, double averageScore) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.projectTitle = projectTitle;
        this.averageScore = averageScore;
    }

    public Long getTeamId() { return teamId; }
    public String getTeamName() { return teamName; }
    public String getProjectTitle() { return projectTitle; }
    public double getAverageScore() { return averageScore; }
    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }
}