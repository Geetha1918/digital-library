package com.Geetha.digitalLibrary.enums;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonDeserialize
@JsonSerialize

public enum IssueStatus {
    ACTIVE,
    RETURNED,
    OVERDUE,
    LOST
}

