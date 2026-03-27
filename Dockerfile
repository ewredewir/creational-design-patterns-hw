FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copy all projects
COPY project1_factory_prototype/ /app/project1_factory_prototype/
COPY project2_singleton/ /app/project2_singleton/
COPY project3_type_object/ /app/project3_type_object/
COPY driver/ /app/driver/

# Compile all projects
RUN cd /app/project1_factory_prototype && javac *.java && \
    cd /app/project2_singleton && javac *.java && \
    cd /app/project3_type_object && javac *.java && \
    cd /app/driver && javac MainDriver.java

# Default: run the main driver that triggers all projects
CMD ["java", "-cp", "/app/driver", "MainDriver"]
