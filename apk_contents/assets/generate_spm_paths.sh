#!/bin/bash

# Script that generates all the directories and files needed to work with Swift Package Manager
set -eo pipefail

BASE_DIR=$( dirname $(realpath "$0") )/..
cd $BASE_DIR

WORKINGHEADERDIR=$BASE_DIR/_workingheaderdir
mkdir -p $WORKINGHEADERDIR

# now generate the ElCaminoObjC target's umbrella header
echo "Generating umbrella header for ObjC ElCamino target..."
cd $BASE_DIR
PUBLICHEADERDIR="platform/ios/ElCaminoLib/gen"
ECHEADERFILE="${WORKINGHEADERDIR}/ElCamino.h"
ECHEADERFILE_FINAL="$BASE_DIR/$PUBLICHEADERDIR/ElCamino.h"
rm -f $ECHEADERFILE_FINAL
HEADERTXT="
//
//  ElCamino.h
//
//  Auto-generated umbrella header from generate_spm_paths.sh
//

#ifndef ElCamino_h
#define ElCamino_h
"
echo "$HEADERTXT" > $ECHEADERFILE
for filename in $PUBLICHEADERDIR/*.h; do
    filename=$(basename $filename)
    if [[ "$filename" != *"+Private"* ]]; then
        #echo "Add $filename"
        #echo "#import <ElCamino/$filename>" >> $ECHEADERFILE
        echo "#import \"$filename\"" >> $ECHEADERFILE
    fi
done

# Also add the umbrella headers for the new targets, so they're included in the 'ElCamino' module used by existing consumers
# Once we break ElCamino into individual packages we'll update the consuming packages to include them directly
echo "
// Import the umbrella headers for the new targets so they're included in the 'ElCamino' module
#import <CorePlatformObjC/CorePlatformObjC.h>
#import <GeospatialCppSDKObjC/GeospatialCppSDKObjC.h>
#import <LocationCppSDKObjC/LocationCppSDKObjC.h>
#import <LocationCppModelObjC/LocationCppModelObjC.h>
" >> $ECHEADERFILE

echo "
#endif /* ElCamino_h */" >> $ECHEADERFILE
mv $ECHEADERFILE $ECHEADERFILE_FINAL

rm -rf $WORKINGHEADERDIR
echo "Done."
