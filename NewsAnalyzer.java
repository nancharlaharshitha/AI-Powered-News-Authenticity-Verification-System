package src;

import java.util.ArrayList;

public class NewsAnalyzer {

    ArrayList<String> fakeWords = new ArrayList<>();

    public NewsAnalyzer() {

        fakeWords.add("shocking");
        fakeWords.add("viral");
        fakeWords.add("secret");
        fakeWords.add("miracle");
        fakeWords.add("breaking");
        fakeWords.add("unbelievable");
    }

    public int analyze(String news) {

        int fakeScore = 0;

        news = news.toLowerCase();

        for(String word : fakeWords) {

            if(news.contains(word)) {

                fakeScore += 20;
            }
        }

        if(news.contains("!!!")) {

            fakeScore += 10;
        }

        return fakeScore;
    }
}