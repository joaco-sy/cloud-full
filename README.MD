# AWS EKS GitOps Platform Lab
---
## Overview

All folders have a README.MD soooo all the tecnical data is in there this file is something for me to take notes and have something to remember.

This project demonstrates how to build a **cloud-native platform** on AWS using **Infrastructure as Code, GitOps, and Kubernetes autoscaling**.

The platform provisions a Kubernetes environment using Terraform, deploys applications through **GitOps with ArgoCD**, and automatically scales compute resources using **Karpenter**.

The architecture is designed to support applications that experience low traffic most of the year but require massive scaling during short peak events.

---
## Architecture

High-Level Architecture
```
User
 ↓
Route53
 ↓
Application Load Balancer
 ↓
Ingress Controller
 ↓
Kubernetes Services
 ↓
Application Pods
```

Autoscaling flow:
```
Traffic spike
 ↓
Horizontal Pod Autoscaler scales pods
 ↓
Pods require more compute capacity
 ↓
Karpenter provisions EC2 instances
 ↓
Instances join cluster as worker nodes
```
---
### Infrastructure Components
---
#### Networking

The infrastructure runs inside a Virtual Private Cloud (VPC) with two subnet types.

Public Subnet (Contains resources exposed to the internet):
* Internet Gateway
* NAT Gateway
* Application Load Balancer

Private Subnet (Contains internal infrastructure):
* EKS worker nodes
* Kubernetes pods
* Karpenter autoscaler
* Pods run in private subnets to improve security.

#### AWS Services Used

Compute:

* Amazon EKS (Managed Kubernetes cluster that runs the application workloads.)
* Amazon EC2 (Provides compute instances dynamically created by Karpenter.

Networking:
* Amazon Route 53
* DNS routing for public application endpoints.
* Application Load Balancer
* Handles HTTP/HTTPS traffic and routes it to Kubernetes ingress.
* Internet Gateway
* Allows internet access to public resources.
* NAT Gateway
* Allows private resources to access the internet.

Containers:

* Amazon Elastic Container Registry
* Stores container images used by the Kubernetes workloads.

Storage:
* Amazon S3 (Used as a remote backend for Terraform state management.)

#### Kubernetes Platform Components

The cluster runs several platform services:

| Component            | Purpose                             |
| -------------------- | ----------------------------------- |
| ArgoCD               | GitOps deployment automation        |
| Ingress Controller   | Routes external traffic to services |
| Prometheus / Grafana | Monitoring and metrics              |
| Metrics Server       | Required for autoscaling            |
| Kyverno              | Policy enforcement                  |
| Karpenter            | Node autoscaling                    |

---

#### Infrastructure Provisioning

Infrastructure is deployed using Terraform.

Terraform provisions:

* VPC
* Subnets
* NAT Gateway
* EKS cluster
* Kubernetes providers
* ArgoCD installation
* Terraform state is stored in S3.


---
## Autoscaling Strategy

This project implements cold-start scaling, Instead of running many nodes continuously:

Normal state, Cluster exists, Worker nodes = minimal

During traffic spikes:

```
Pods scale
 ↓
Karpenter provisions nodes
 ↓
Nodes join cluster
 ↓
Pods scheduled
```

This architecture enables:

* cost optimization
* rapid burst scaling
* event-based workloads
---

### GitOps Workflow

The platform follows a GitOps deployment model.

Workflow:
```
Developer pushes code
 ↓
Git repository updated
 ↓
ArgoCD detects changes
 ↓
Kubernetes manifests synchronized
 ↓
Application deployed automatically
```
This enables:

* declarative infrastructure
* automated deployments
* version-controlled environments

### Deployment Flow

Application deployment process:
```
Developer builds container image
 ↓
Push image to ECR
 ↓
Update Kubernetes manifest
 ↓
Commit to GitOps repository
 ↓
ArgoCD syncs change
 ↓
Kubernetes deploys new version
```

### Cost Optimization Strategy

The platform minimizes idle infrastructure cost by:

* keeping minimal worker nodes
* using Karpenter for dynamic scaling
* provisioning EC2 instances only when needed

Typical lifecycle:
```
Low traffic
Nodes = minimal
 ↓
Traffic spike
Nodes scale automatically
 ↓
Traffic drops
Nodes terminate
```

---

## CICD Tekton 

mmmmh documentation WIP

---

## Repository Structure

```
apps-repo/
 ├ app-front
 └ app-back

cert-manager/
 └ cert-manager.yaml

gitops/
 ├ apps
 │   ├ app-front.yaml
 │   └ app-back.yaml
 ├ bootstrap
 │   └ root-app.yaml
 └ platform
     ├ autoscaling.yaml
     ├ ingress.yaml
     ├ monitoring.yaml
     ├ metrics-server.yaml
     └ security.yaml

grafana-crd/
 ├ all.yaml
 ├ dashboards-main.json
 ├ grafana-datasource.yaml
 ├ grafana-observability.yaml
 └ grafana-rbac.yaml

infra/
 ├ network.tf
 ├ eks.tf
 ├ argocd.tf
 ├ provider.tf
 └ tfstate.tf

sealed-secret/
 ├ base/
 │   ├ controller.yaml
 │   ├ kustomization.yaml
 │   ├ sc-patch.yaml
 │   └ sealed-secret-namespace.yaml
 └ deploy.sh

tekton/
 ├ pipeline/
 │   └ devsecops-pipeline.yaml
 ├ task/
 │   ├ muchas-taks.yaml
 │   └ ETC.yaml
 ├ triggers/
 │   └ all-triggers.yaml
 └ workspaces/
     └ pvc.yaml
```


---
### Future Improvements

Potential enhancements include:

* IAM Roles for Service Accounts (IRSA)
* AWS Load Balancer Controller
* Secrets management with AWS Secrets Manager
* VPC endpoints for private AWS access
* Spot instances for cheaper scaling

Learning Goals (This project demonstrates several platform engineering practices):

* Infrastructure as Code
* Kubernetes cluster architecture
* GitOps workflows
* cloud-native autoscaling
* secure networking design
* cost-aware infrastructure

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