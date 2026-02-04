package com.example.momentum_sportsclubmanagement;

public class TournamentModel {


        private String id;
        private String tournamentName;
        private String sportType;

        public TournamentModel(String id, String tournamentName, String sportType) {
            this.id = id;
            this.tournamentName = tournamentName;
            this.sportType = sportType;
        }

        public String getId() {
            return id;
        }

        public String getTournamentName() {
            return tournamentName;
        }

        public String getSportType() {
            return sportType;
        }
    }


