CleanText

CleanText is a chat application with automatic moderation. A machine learning model scores every message for toxic language. Flagged messages appear on an admin dashboard, where the admin can warn the sender, block them, or keep them.

What the application does. Users register and log in with JWT, then chat in private conversations or in rooms, with text or voice messages. Every text message is sent to an AI service, which returns the probability that the message is toxic. A message with a probability of 0.5 or higher is marked as not clean. Admins can then review the flagged messages, send a warning, or block the sender, and each user has a warnings counter.

What I worked on. I built the three parts of the project: the Angular chat interface, the Spring Boot backend with Spring Security, JWT and PostgreSQL, and the FastAPI service that serves the model. I also trained the model and built the moderation statistics for the admin.

The data and machine learning side. The model is a scikit-learn pipeline. The text is turned into TF-IDF features using single words and word pairs, and a logistic regression classifies it as clean or toxic. The data is split into training and test sets with a stratified split, so both sets keep the same share of toxic and clean examples, and the model is evaluated with a classification report. The decision threshold is 0.5 and it can be changed. The training script is ai-service/cleantext-ia/train_toxic_model.py.

The moderation statistics. The admin dashboard gets its numbers from a statistics endpoint that calculates the total number of messages, the number of clean messages, the number of toxic messages, and the toxic ratio, which is toxic messages divided by all messages. It also returns the last 20 flagged messages, and the warnings per user are stored in the database. These are simple monitoring indicators for a moderation team.

Limits. The model was trained on a small CSV file of words and phrases, so this project is a working prototype, not a production moderation system, and I do not claim performance numbers for it. It only understands English, and it can miss context and sarcasm because it only looks at words. The next steps would be to train it on a much larger public dataset, to compare precision and recall for the toxic class and choose the threshold from the results, and to try a transformer model.

How to run it. Start the AI service from the ai-service/cleantext-ia folder with uvicorn toxic_api:app. For the backend, which needs Java 17, set your database settings in application.properties, go into backend/cleantext and run ./mvnw spring-boot:run. For the frontend, go into frontend/cleantext-frontend, run npm install, then npm start.
