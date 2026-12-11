require 'json'

package = JSON.parse(File.read(File.join(__dir__, 'package.json')))

Pod::Spec.new do |s|
  s.name = 'CapawesomeCapacitorFacebookSignIn'
  s.version = package['version']
  s.summary = package['description']
  s.license = package['license']
  s.homepage = package['repository']['url']
  s.author = package['author']
  s.source = { :git => package['repository']['url'], :tag => s.version.to_s }
  s.source_files = 'ios/Sources/**/*.{swift,h,m,c,cc,mm,cpp}'
  s.ios.deployment_target = '16.0'
  s.dependency 'Capacitor'
  # NEVER allow 18.1.0 to 19.0.1. Their frameworks can stop an app from starting after an App Store update (facebook-ios-sdk issue 3997).
  s.dependency 'FBSDKLoginKit', '~> 18.0.0'
  s.static_framework = true
  s.swift_version = '5.1'
end
