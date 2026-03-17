
# DevSecOps Tekton Pipeline

## Overview

Este proyecto implementa **DevSecOps CI/CD pipelines** usando **Tekton** corriendo en kubernetes.
La pipeline automatiza el proceso de buildeo, escaneo, firmado y deploy para una app **frontend and backend** integrando varios escaneos de seguridad en el workflow.

El objetivo de este proyecto es demostrar **una solucion CICD moderna y segura para el desarrollo**, incluyendo:

* Detección de Secret
* Analisis de Dependencias
* Analisis de codigo Estatico
* Generacion SBOM
* Escaneo de vulnerabilidad de imagenes
* Firmado de contenedores
* Deploys Automatizados

Esta pipeline funciona con triggers automaticos via Git webhooks utilizando Tekton triggers.

---

# Estructura del Proyecto

```

tekton/
  ├── pipelines/
  │   └── devsecops-pipeline.yaml
  │
  ├── tasks/
  │   ├── 01-clone-repo.yaml
  │   ├── 02-trufflehog-scan.yaml
  │   ├── 03-dependency-check.yaml
  │   ├── 04-sonarqube-scan.yaml
  │   ├── 05-get-image-tag.yaml
  │   ├── 06-build-backend-image.yaml
  │   ├── 07-build-frontend-image.yaml
  │   ├── 08-push-image.yaml
  │   ├── 09-sbom-gen.yaml
  │   ├── 10-trivy-image-scan.yaml
  │   ├── 11-image-signing.yaml
  │   └── 12-deploy-qa.yaml
  │
  ├── triggers/
  │   ├── event-listener.yaml
  │   ├── trigger-binding.yaml
  │   └── trigger-template.yaml
  │
  └── workspaces/
      └── pvc.yaml

```

---

# Pipeline Workflow

La pipeline sigue este workflow:

```
Git Push
   ↓
Webhook Trigger
   ↓
EventListener
   ↓
PipelineRun
   ↓
DevSecOps Pipeline
```

## Stages

### 1. Repository Clone
(me canse de escribir en spanglish sigo en eng - es kill issue)
The pipeline clones the application repository into a shared workspace.

Task:

```
clone-repo
```

---

### 2. Secret Scanning

The repository is scanned for hardcoded secrets such as:

* API keys
* Tokens
* passwords

Tool used:

```
TruffleHog
```

Task:

```
trufflehog-scan
```

---

### 3. Dependency Vulnerability Scan (SCA)

Dependencies of both frontend and backend applications are scanned for known vulnerabilities.

Tool used:

```
OWASP Dependency Check
```

Task:

```
dependency-check
```

---

### 4. Static Application Security Testing (SAST)

Static analysis is performed on the source code to detect:

* security vulnerabilities
* code smells
* bugs
* maintainability issues

Tool used:

```
SonarQube
```

Task:

```
sonarqube-scan
```

---

### 5. Image Tag Generation

A unique image tag is generated based on the Git commit SHA to ensure traceability.

Task:

```
get-image-tag
```

Example tag:

```
frontend:3f52c1a
backend:3f52c1a
```

---

### 6. Container Image Build

The frontend and backend images are built using container build tools inside Kubernetes.

Tool used:

```
Buildah
```

Tasks:

```
build-backend-image
build-frontend-image
```

---

### 7. Push Images to Container Registry

After building the images, they are pushed to a container registry.

Example registries:

```
DockerHub
Harbor
GitHub Container Registry
```

Task:

```
push-image
```

---

### 8. SBOM Generation

A **Software Bill of Materials (SBOM)** is generated for both images.

This provides a complete inventory of packages inside the container.

Tool used:

```
Syft
```

Output:

```
sbom-frontend.json
sbom-backend.json
```

Task:

```
sbom-gen
```

---

### 9. Container Vulnerability Scan

Container images are scanned for vulnerabilities.

Tool used:

```
Trivy
```

Scan includes:

* OS packages
* language dependencies
* vulnerabilities
* CVE detection

Output:

```
trivy-frontend-report.json
trivy-backend-report.json
```

Task:

```
trivy-image-scan
```

---

### 10. Image Signing

Images are cryptographically signed to ensure integrity and authenticity.

Tool used:

```
Cosign
```

Signing ensures that only trusted images are deployed.

Task:

```
image-signing
```

---

### 11. Deployment to QA Environment

After all checks pass, the pipeline deploys the application to the QA environment by updating the Kubernetes deployment image.

Tool used:

```
kubectl
```

Task:

```
deploy-qa
```

---

# Tekton Triggers

The pipeline is executed automatically using Tekton Triggers.

### Components

| Component       | Purpose                                  |
| --------------- | ---------------------------------------- |
| EventListener   | Receives webhook events                  |
| TriggerBinding  | Extracts parameters from webhook payload |
| TriggerTemplate | Creates PipelineRun                      |

Directory:

```
tekton/triggers/
```

Workflow:

```
Git Push
 ↓
Webhook
 ↓
EventListener
 ↓
TriggerBinding
 ↓
TriggerTemplate
 ↓
PipelineRun
```

---

# Kubernetes Resources

The pipeline relies on several Kubernetes resources.

### Workspace

A PersistentVolumeClaim is used as a shared workspace between tasks.

Location:

```
tekton/workspaces/pvc.yaml
```

---

### Secrets

The following secrets must exist in the cluster:

```
sonarqube-token
cosign-key
registry-credentials
```

---

# Security Layers Implemented

This pipeline implements multiple layers of security:

| Security Layer       | Tool                   |
| -------------------- | ---------------------- |
| Secret detection     | TruffleHog             |
| Dependency scanning  | OWASP Dependency Check |
| Static code analysis | SonarQube              |
| SBOM generation      | Syft                   |
| Container scanning   | Trivy                  |
| Image signing        | Cosign                 |

---

# Deployment Architecture

```
Kubernetes Cluster
│
├── cicd namespace
│   ├── Tekton Pipelines
│   ├── Tekton Tasks
│   └── Tekton Triggers
│
├── backend namespace
│   └── backend deployment
│
└── frontend namespace
    └── frontend deployment
```

---

# How to Run

## Deploy Tekton resources

```
kubectl apply -f tekton/tasks/
kubectl apply -f tekton/pipelines/
kubectl apply -f tekton/workspaces/
kubectl apply -f tekton/triggers/
```

---

## Configure webhook

Add a webhook in the Git repository pointing to the EventListener service.

Example:

```
http://<cluster-ip>:<port>
```

Trigger event:

```
push
```

---

# Future Improvements

Possible improvements for this pipeline include:

* multi-environment deployments (dev / staging / production)
* policy enforcement
* artifact storage
* security dashboard integration
* parallel pipeline optimization
* branch-based pipelines
* GitOps integration

---

# Purpose of this Project

This project demonstrates how to implement a **secure CI/CD pipeline in Kubernetes using Tekton**, integrating modern **DevSecOps practices** and supply-chain security controls.

It can serve as a reference architecture for:

* Kubernetes CI/CD
* DevSecOps pipelines
* container security workflows
* software supply-chain security

---

# Pre-requisites for this to work 

Tekton RBAC:
```
Role:
  verbs: ["get","update","patch"]
  resources: ["deployments"]
```

sonarquebe: 
You need sonar already deployed in the cluster and a token
```
sonarqube-scan <--- (kubectl create secret generic sonarqube-token --from-literal=token=YOUR_TOKEN -n cicd)
```


image-signing:
cosign generate-key-pair
this gens (cosign.key cosign.pub)
```
kubectl create secret generic cosign-key \
  --from-file=cosign.key \
  -n cicd

cosign verify \
  --key cosign.pub \
  myrepo/frontend:latest 

cosign attest \
  --key cosign.key \
  --predicate sbom-frontend.json \
  --type cyclonedx \
  myrepo/frontend:latest

kubectl create secret docker-registry registry-creds \
  --docker-server=https://index.docker.io/v1/ \
  --docker-username=USER \
  --docker-password=PASSWORD \
  --docker-email=EMAIL \
  -n cicd
```

```
kubectl get svc -n cicd
el-devsecops-listener
kubectl patch svc el-devsecops-listener \
  -n cicd \
  -p '{"spec": {"type": "NodePort"}}'
```

```⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠠⠴⠶⠾⠿⠿⠿⢶⣦⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⢿⣿⣆⠐⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠿⠿⠆⠹⠦⠀⠀⠀⠀⠀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣤⣤⣤⣀⠐⣶⣶⣶⣶⣶⣶⡀⢀⣀⣀⠀⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⢿⣿⡆⢹⡿⠻⢿⣿⣿⣷⠈⠿⠛⠁⠀⠀
⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣤⣴⣾⣷⣤⣉⣠⣾⣷⣦⣼⣿⣿⣿⣧⠀⠀⠀⠀⠀
⠀⣶⣶⣶⣶⣶⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀
⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄⠀⠀⠀
⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣛⠻⢧⣘⡷⠀⠀⠀
⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⠀⠀⣉⠛⠿⣷⣦⣌⠁⠀⠀⠀
⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣠⠘⠀⠀⢹⣿⣶⣶⠀⠀⠀⠀⠀⠀
⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⠀⢺⣿⠀⠀⠀⠘⣿⣿⡟⠀⠀⠀⠀⠀⠀
⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⠀⠀⠀⠀⠁⠀⠀⠀⠀⠻⡟⠃⠀⠀⠀⠀⠀⠀
⠀⠛⠛⠛⠛⠛⠛⠛⠛⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
```