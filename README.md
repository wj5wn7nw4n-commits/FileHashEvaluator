# FileHashEvaluator

Выберите алгоритм и перетащите один файл в окно или нажмите «Выбрать файл». Результат автоматически копируется в буфер обмена.

Ветка main содержит консольную утилиту. Передайте путь и при необходимости имя алгоритма вторым аргументом. В gui добавлен выбор файла, в gui-dropdown-menu — список алгоритмов. Итоговое окно находится в drag-and-drop.

## Запуск

Откройте каталог с pom.xml как Maven-проект в NetBeans или IntelliJ IDEA и запустите filehashevaluator.Main на JDK 17 или новее. В PowerShell из корня проекта доступны команды

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src,test -Recurse -Filter *.java).FullName
java -ea -cp out filehashevaluator.Check
java -cp out filehashevaluator.Main
```

[Материалы курса СПбГУПТД](https://kit.sutd.ru/classrooms/ap2/)
