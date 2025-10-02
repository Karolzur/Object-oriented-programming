class DraftCover {
    LineUp suggestion;
    LineUp solution;
    
    public DraftCover(LineUp x, LineUp y) {
        this.suggestion = x;
        this.solution = y;
    }
    
    public LineUp getLineUp() {
        return suggestion;
    }
    
    public int getNumGood() {
        int NumGood = 0;
        for (int i = 0; i < 6; i++) {
            char suggest = suggestion.getMusician(i);
            char solut = solution.getMusician(i);
            if (suggest == solut) {
                NumGood += 1;
            }
        }
    return NumGood;
    }
    
    public int getNumTooLeft() {
        int TooLeft = 0;
        for (int i = 0; i < 6; i++) {
            char suggest = suggestion.getMusician(i);
            for (int x = 0; x < 6; x++) {
                char solut = solution.getMusician(x);
                if ((suggest == solut) && (i < x)) {
                    TooLeft += 1;
                }
            }
        }
    return TooLeft;
    }
    
    public int getNumTooRight() {
        int TooRight = 0;
        for (int i = 0; i < 6; i++) {
            char suggest = suggestion.getMusician(i);
            for (int x = 0; x < 6; x++) {
                char solut = solution.getMusician(x);
                if ((suggest == solut) && (i > x)) {
                    TooRight += 1;
                }
            }
        }
    return TooRight;
    }
    
    public boolean isCorrect() {
            if (getNumGood() == 6) {
                return true;
            }else {
                return false;
            }
    }
    
    public String toString() {
        return suggestion + " (Too left " + getNumTooLeft() + ", Good " + getNumGood() + ", Too right " + getNumTooRight() + ")";
    }

}
