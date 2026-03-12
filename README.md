# Exemplo Maven

Este projeto e um exemplo Java simples usando Maven.

## O que esta acontecendo no pom.xml

O arquivo `pom.xml` e o arquivo central de configuracao do Maven. Ele define:

1. Metadados do projeto.
2. Versao de Java usada na compilacao.
3. Plugin para executar a classe principal.

### 1) Cabecalho do projeto e schema XML

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
		 xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
		 xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
```

- Define que este arquivo segue o modelo de POM do Maven.
- Informa o schema oficial para validacao da estrutura XML.

### 2) modelVersion

```xml
<modelVersion>4.0.0</modelVersion>
```

- Diz ao Maven qual versao do modelo de POM esta sendo usada.
- `4.0.0` e o padrao atual para projetos Maven classicos.

### 3) Identificacao do projeto

```xml
<groupId>com.example</groupId>
<artifactId>maven-exemplo</artifactId>
<version>1.0.0</version>
```

- `groupId`: organizacao/logica do projeto (normalmente parecido com pacote Java).
- `artifactId`: nome do artefato gerado (nome base do jar).
- `version`: versao do artefato.

Com isso, a coordenada Maven do projeto fica:

`com.example:maven-exemplo:1.0.0`

### 4) properties (configuracoes reutilizaveis)

```xml
<properties>
	<maven.compiler.source>25</maven.compiler.source>
	<maven.compiler.target>25</maven.compiler.target>
	<project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
```

- `maven.compiler.source`: linguagem Java usada no codigo-fonte (Java 25).
- `maven.compiler.target`: versao de bytecode gerada (tambem 25).
- `project.build.sourceEncoding`: codificacao de arquivos (UTF-8).

Importante: para compilar com sucesso, o JDK instalado precisa suportar Java 25.

### 5) build + plugin de execucao

```xml
<build>
	<plugins>
		<plugin>
			<groupId>org.codehaus.mojo</groupId>
			<artifactId>exec-maven-plugin</artifactId>
			<version>3.5.0</version>
			<configuration>
				<mainClass>com.example.App</mainClass>
			</configuration>
		</plugin>
	</plugins>
</build>
```

- Adiciona o plugin `exec-maven-plugin` ao ciclo de build.
- Esse plugin permite executar a aplicacao diretamente com Maven.
- `mainClass` aponta para a classe com metodo `public static void main`, neste caso `com.example.App`.

## Estrutura do projeto

- `pom.xml`: configuracao do Maven.
- `src/main/java/com/example/App.java`: classe principal.

## Como executar

No terminal, dentro desta pasta:

```bash
mvn compile exec:java
```

Para passar um nome como argumento para o `main`:

```bash
mvn compile exec:java -Dexec.args="Gabriel"
```

## Observacao sobre ambiente

Se o comando `mvn` nao for reconhecido, o Maven nao esta no `PATH` do sistema.
