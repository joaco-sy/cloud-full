resource "kubernetes_manifest" "root_app" {
  depends_on = [module.eks, helm_release.argocd]

  manifest = yamldecode(
    file("${path.module}/../gitops/bootstrap/root-app.yaml")
  )
}