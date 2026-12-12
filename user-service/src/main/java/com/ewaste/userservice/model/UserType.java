package com.ewaste.userservice.model;

/**
 * The kind of user. Stored in the database as text (e.g. "SCHOOL").
 * In JSON, send exactly one of: HOUSEHOLD, BUSINESS, SCHOOL.
 */
public enum UserType {
    HOUSEHOLD,
    BUSINESS,
    SCHOOL
}
