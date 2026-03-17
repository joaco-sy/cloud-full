# Terraform EKS GitOps Bootstrap

This Terraform project provisions an AWS EKS cluster and bootstraps a GitOps workflow using ArgoCD for DAY2 operations.

## Architecture

The infrastructure deployed by this project includes:

* VPC
* EKS Cluster
* Managed Node Group
* ArgoCD installed via Helm
* GitOps bootstrap application

```
              Developer
                  │ push code
                  ▼
             GitHub Repos
  ┌─────────────────────────────────┐
  │                                 │
  │  apps repo                      │
  │  gitops repo                    │
  │  infra repo (terraform)         │
  │                                 │
  └───────────────┬─────────────────┘
                  │ Terraform
                  ▼
           AWS Infrastructure (created via Terraform)
```
```

Terraform
    │       ──────────────── AWS CLOUD ────────────────
AWS Cloud
    └ Region
        ├ VPC
        │  ├ Public Subnets
        │  │     ├ Internet Gateway
        │  │     └ Load Balancer (Ingress)
        │  │            └ Ingress Controller
        │  │
        │  └ Private Subnets
        │         ├ EKS Worker Nodes
        │         │      ├ Pods
        │         │      ├ Application Pods
        │         │      ├ ArgoCD
        │         │      │ ├ Root App (App of Apps)
        │         │      │ └ GitOps workloads
        │         │      ├ Monitoring Stack (Prometheus/Grafana)
        │         │      └ Security Policies (Kyverno)
        │         └ Karpenter Nodes
        │               └ On-demand EC2 nodes
        │
        ├ EKS Control Plane (AWS managed)
        ├ Elastic Container Registry
        │   └ Container images
        └ Bucket S3
            └ Terraform remote state

```
## Components

### VPC
Provisioned using the official Terraform AWS VPC module.

Resources created:

* Public subnets
* Private subnets
* NAT Gateway
* Route tables

### EKS Cluster

Provisioned using:

terraform-aws-modules/eks/aws

Configuration:

* Private endpoint access
* Managed node group
* IRSA enabled

### ArgoCD

Installed via Helm using:

https://argoproj.github.io/argo-helm

Namespace: argocd

### GitOps Bootstrap

A Kubernetes manifest deploys the root ArgoCD application:

gitops/bootstrap/root-app.yaml

This enables the **App of Apps** pattern. (if you need more info no se pa manejate, ahre dea. inside the folder is a README.MD file check it out)

## Terraform Backend

State is stored in:

* S3 bucket
* DynamoDB table for locking

Example backend:

* S3: terraform-state-lab
* Key: eks/terraform.tfstate
* DynamoDB: terraform-locks

## Prerequisites

Required tools:

* an allen key
* Terraform >= 1.5
* AWS CLI
* drill
* kubectl
* Helm

AWS credentials must be configured:

aws configure

## Deployment

Initialize Terraform:


terraform init

Plan the deployment:

terraform plan

Apply the infrastructure:

terraform apply


## ArgoCD Access

After deployment, retrieve the ArgoCD service:


kubectl get svc -n argocd


Then login using the admin password:


kubectl -n argocd get secret argocd-initial-admin-secret
-o jsonpath="{.data.password}" | base64 -d


## Destroy

To destroy the environment:


terraform destroy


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