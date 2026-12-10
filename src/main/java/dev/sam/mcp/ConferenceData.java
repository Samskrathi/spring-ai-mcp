package dev.sam.mcp;

import java.util.List;

/** Matches the top-level shape of sessions.json: { "conference": {...}, "sessions": [...] } */
public record ConferenceData(Conference conference, List<Session> sessions) {
}
