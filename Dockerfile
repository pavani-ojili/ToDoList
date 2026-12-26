FROM tomcat:10.1-jdk17
COPY . /usr/local/tomcat/webapps/ROOT/
WORKDIR /usr/local/tomcat/webapps/ROOT/WEB-INF
RUN mkdir -p classes && javac -cp /usr/local/tomcat/lib/servlet-api.jar -d classes src/com/todo/*.java
EXPOSE 8080