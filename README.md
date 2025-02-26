# chitalishta-crawler
Generate CSV file in the docker container
docker exec -it -u postgres pgdocker \
psql -d chitalishta_db -c "COPY (SELECT * FROM chitalishte JOIN information_card ON chitalishte.id = information_card.chitalishte_id WHERE information_card.year >= 2020) TO STDOUT WITH (FORMAT CSV, HEADER)" > chitalishta_data_region1.csv

Copy the CSV from docker container to local machine 
docker cp eae1a1ecf287:information_cards.csv .


Update query:
psql -d chitalishta_db -c "COPY (SELECT
chitalishte.*,
information_card.year AS \"Година\",  
information_card.total_members_count AS \"Общ брой на членовете\",
information_card.membership_applications AS \"Подадени молби за членство\",
information_card.new_members AS \"Новоприети членове\",
information_card.rejected_members AS \"Брой отказани молби\",
information_card.library_activity AS \"Библиотечно-информационна дейност\",
information_card.participation_in_live_human_treasures_regional AS \"регионална листа\",
information_card.participation_in_live_human_treasures_national AS \"национална листа\",
information_card.workshops_clubs_arts AS \"Кръжоци, клубове и школи по изкуствата\",
information_card.workshops_clubs_arts_text AS \"Кръжоци - текст\",
information_card.language_courses AS \"Езикови школи и курсове\",
information_card.language_courses_text AS \"Езикови школи и курсове - текст\",
information_card.kraeznanie_clubs AS \"Клубове по краезнание\",
information_card.kraeznanie_clubs_text AS \"Клубове по краезнание - текст\",
information_card.museum_collections AS \"Музейни колекции\",
information_card.museum_collections_text AS \"Музейни колекции - текст\",
information_card.folklore_formations AS \"Фолклорни състави и формации\",
information_card.theatre_formations AS \"Театрални състави\",
information_card.dancing_groups AS \"Танцови състави и групи\",
information_card.modern_ballet AS \"Групи за класически и/или модерен балет\",
information_card.vocal_groups AS \"Вокални групи\",
information_card.other_clubs AS \"Други клубове\",
information_card.participation_in_events AS \"Участие в събития\",
information_card.projects_participation_leading AS \"Проекти самостоятелно\",
information_card.projects_participation_partner AS \"Проекти в сътрудничество\",
information_card.disabilities_and_volunteers AS \"Работа с увреждания\",
information_card.other_activities AS \"Други дейности\",
information_card.subsidiary_count AS \"Субсидирана численост\",
information_card.employees_count AS \"Общ персонал\",
information_card.employees_with_higher_education AS \"Специалисти с висше\",
information_card.employees_specialized AS \"Специализирани длъжности\",
information_card.administrative_positions AS \"Административни длъжности\",
information_card.supporting_employees AS \"Помощен персонал\",
information_card.participation_in_trainings AS \"Участие в обучения\",
information_card.sanctions_for31and33 AS \"Наложени санкции\"
FROM chitalishte
LEFT JOIN information_card ON chitalishte.id = information_card.chitalishte_id
WHERE information_card.year = 2023 AND chitalishte.region='БУРГАС') TO STDOUT WITH (FORMAT CSV, HEADER)" > chitalishta_data_region2v2.csv
